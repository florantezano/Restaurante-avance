package controller;

import dao.MesaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Mesa;
import model.Usuario;
import utils.Constantes;

@WebServlet(name = "MesaServlet", urlPatterns = {"/MesaServlet"})
public class MesaServlet extends HttpServlet {

    private final MesaDAO dao = new MesaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }
        switch (accion) {
            case "nuevo" -> {
                if (!esAdmin(request)) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
                request.getRequestDispatcher("/jsp/mesas/registro.jsp").forward(request, response);
            }
            case "editar" -> {
                if (!esAdmin(request)) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
                request.setAttribute("mesa", dao.buscarPorId(Integer.parseInt(request.getParameter("id"))));
                request.getRequestDispatcher("/jsp/mesas/edicion.jsp").forward(request, response);
            }
            case "eliminar" -> {
                if (!esAdmin(request)) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
                dao.eliminar(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect(request.getContextPath() + "/MesaServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", dao.listar());
                request.getRequestDispatcher("/jsp/mesas/listado.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!esAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        request.setCharacterEncoding("UTF-8");
        Mesa m = new Mesa();
        String idParam = request.getParameter("idMesa");
        if (idParam != null && !idParam.isEmpty()) {
            m.setIdMesa(Integer.parseInt(idParam));
        }
        m.setNumero(Integer.parseInt(request.getParameter("numero")));
        m.setCapacidad(Integer.parseInt(request.getParameter("capacidad")));
        m.setEstado(request.getParameter("estado"));
        m.setUbicacion(request.getParameter("ubicacion"));

        String accion = request.getParameter("accion");
        if ("editar".equals(accion) || "actualizar".equals(accion)) {
            dao.editar(m);
        } else {
            dao.registrar(m);
        }
        response.sendRedirect(request.getContextPath() + "/MesaServlet?accion=listar");
    }

    private boolean esAdmin(HttpServletRequest request) {
        Usuario u = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        return u != null && Constantes.ROL_ADMIN.equals(u.getNombreRol());
    }
}
