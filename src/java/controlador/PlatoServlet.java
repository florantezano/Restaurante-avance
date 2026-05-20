package controlador;

import dao.PlatoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import modelo.Plato;

@WebServlet(name = "PlatoServlet", urlPatterns = {"/PlatoServlet"})
public class PlatoServlet extends HttpServlet {

    private final PlatoDAO dao = new PlatoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo" ->
                request.getRequestDispatcher("/jsp/platos/registro.jsp")
                        .forward(request, response);
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("plato", dao.buscarPorId(id));
                request.getRequestDispatcher("/jsp/platos/edicion.jsp")
                        .forward(request, response);
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(id);
                response.sendRedirect(request.getContextPath() + "/PlatoServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", dao.listar());
                request.getRequestDispatcher("/jsp/platos/listado.jsp")
                        .forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        Plato p = new Plato();
        String idParam = request.getParameter("idPlato");
        if (idParam != null && !idParam.isEmpty()) {
            p.setIdPlato(Integer.parseInt(idParam));
        }
        p.setNombre(request.getParameter("nombre"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setPrecio(Double.parseDouble(request.getParameter("precio")));
        p.setCategoria(request.getParameter("categoria"));
        p.setDisponible("on".equals(request.getParameter("disponible"))
                || "1".equals(request.getParameter("disponible")));

        if ("actualizar".equals(accion)) {
            dao.actualizar(p);
        } else {
            dao.insertar(p);
        }
        response.sendRedirect(request.getContextPath() + "/PlatoServlet?accion=listar");
    }
}
