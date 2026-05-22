package controller;

import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Usuario;
import utils.Constantes;

/**
 * Controlador MVC - Usuarios.
 * GET: listar | nuevo | editar | eliminar
 * POST: registrar | editar
 * Vista: /jsp/usuarios/*.jsp
 */
@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!esAdministrador(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String accion = obtenerAccion(request);
        switch (accion) {
            case "nuevo" -> {
                request.setAttribute("roles", usuarioDAO.listarRoles());
                forward(request, response, "/jsp/usuarios/registro.jsp");
            }
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("usuario", usuarioDAO.buscarPorId(id));
                request.setAttribute("roles", usuarioDAO.listarRoles());
                forward(request, response, "/jsp/usuarios/edicion.jsp");
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                usuarioDAO.eliminar(id);
                redirect(request, response, "/UsuarioServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", usuarioDAO.listar());
                forward(request, response, "/jsp/usuarios/listado.jsp");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (!esAdministrador(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        Usuario usuario = mapearDesdeRequest(request);
        String accion = request.getParameter("accion");

        if (esEdicion(accion)) {
            usuarioDAO.editar(usuario);
        } else {
            usuarioDAO.registrar(usuario);
        }
        redirect(request, response, "/UsuarioServlet?accion=listar");
    }

    private Usuario mapearDesdeRequest(HttpServletRequest request) {
        Usuario u = new Usuario();
        String idParam = request.getParameter("idUsuario");
        if (idParam != null && !idParam.isEmpty()) {
            u.setIdUsuario(Integer.parseInt(idParam));
        }
        u.setNombres(request.getParameter("nombres"));
        u.setApellidos(request.getParameter("apellidos"));
        u.setUsuarioLogin(request.getParameter("usuarioLogin"));
        u.setPassword(request.getParameter("password"));
        u.setEmail(request.getParameter("email"));
        u.setIdRol(Integer.parseInt(request.getParameter("idRol")));
        u.setActivo("on".equals(request.getParameter("activo"))
                || "1".equals(request.getParameter("activo")));
        return u;
    }

    private boolean esAdministrador(HttpServletRequest request) {
        Usuario u = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        return u != null && Constantes.ROL_ADMIN.equals(u.getNombreRol());
    }

    private String obtenerAccion(HttpServletRequest request) {
        String accion = request.getParameter("accion");
        return accion != null ? accion : "listar";
    }

    private boolean esEdicion(String accion) {
        return "editar".equals(accion) || "actualizar".equals(accion);
    }

    private void forward(HttpServletRequest req, HttpServletResponse res, String jsp)
            throws ServletException, IOException {
        req.getRequestDispatcher(jsp).forward(req, res);
    }

    private void redirect(HttpServletRequest req, HttpServletResponse res, String path)
            throws IOException {
        res.sendRedirect(req.getContextPath() + path);
    }
}
