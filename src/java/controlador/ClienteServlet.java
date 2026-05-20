package controlador;

import dao.ClienteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import modelo.Cliente;

@WebServlet(name = "ClienteServlet", urlPatterns = {"/ClienteServlet"})
public class ClienteServlet extends HttpServlet {

    private final ClienteDAO dao = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo" ->
                request.getRequestDispatcher("/jsp/clientes/registro.jsp")
                        .forward(request, response);
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("cliente", dao.buscarPorId(id));
                request.getRequestDispatcher("/jsp/clientes/edicion.jsp")
                        .forward(request, response);
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(id);
                response.sendRedirect(request.getContextPath() + "/ClienteServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", dao.listar());
                request.getRequestDispatcher("/jsp/clientes/listado.jsp")
                        .forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        Cliente c = new Cliente();
        String idParam = request.getParameter("idCliente");
        if (idParam != null && !idParam.isEmpty()) {
            c.setIdCliente(Integer.parseInt(idParam));
        }
        c.setNombre(request.getParameter("nombre"));
        c.setApellido(request.getParameter("apellido"));
        c.setEmail(request.getParameter("email"));
        c.setTelefono(request.getParameter("telefono"));
        c.setDireccion(request.getParameter("direccion"));

        boolean ok;
        if ("actualizar".equals(accion)) {
            ok = dao.actualizar(c);
        } else {
            ok = dao.insertar(c);
        }
        if (ok) {
            response.sendRedirect(request.getContextPath() + "/ClienteServlet?accion=listar");
        } else {
            request.setAttribute("error", "No se pudo guardar. Revise MySQL y el driver JDBC en WEB-INF/lib.");
            request.setAttribute("cliente", c);
            String vista = "actualizar".equals(accion) ? "/jsp/clientes/edicion.jsp" : "/jsp/clientes/registro.jsp";
            request.getRequestDispatcher(vista).forward(request, response);
        }
    }
}
