package controller;

import dao.CategoriaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Categoria;
import model.Usuario;
import utils.Constantes;

/**
 * Controlador MVC - Categorías.
 * GET: listar | nuevo | editar | eliminar
 * POST: registrar | editar
 * Vista: /jsp/categorias/*.jsp
 */
@WebServlet(name = "CategoriaServlet", urlPatterns = {"/CategoriaServlet"})
public class CategoriaServlet extends HttpServlet {

    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!puedeGestionar(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String accion = obtenerAccion(request);
        switch (accion) {
            case "nuevo" ->
                forward(request, response, "/jsp/categorias/registro.jsp");
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("categoria", categoriaDAO.buscarPorId(id));
                forward(request, response, "/jsp/categorias/edicion.jsp");
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                categoriaDAO.eliminar(id);
                redirect(request, response, "/CategoriaServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", categoriaDAO.listar());
                forward(request, response, "/jsp/categorias/listado.jsp");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        if (!puedeGestionar(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        Categoria categoria = mapearDesdeRequest(request);
        String accion = request.getParameter("accion");

        if (esEdicion(accion)) {
            categoriaDAO.editar(categoria);
        } else {
            categoriaDAO.registrar(categoria);
        }
        redirect(request, response, "/CategoriaServlet?accion=listar");
    }

    private Categoria mapearDesdeRequest(HttpServletRequest request) {
        Categoria c = new Categoria();
        String idParam = request.getParameter("idCategoria");
        if (idParam != null && !idParam.isEmpty()) {
            c.setIdCategoria(Integer.parseInt(idParam));
        }
        c.setNombre(request.getParameter("nombre"));
        c.setDescripcion(request.getParameter("descripcion"));
        c.setActivo("on".equals(request.getParameter("activo"))
                || "1".equals(request.getParameter("activo")));
        return c;
    }

    private boolean puedeGestionar(HttpServletRequest request) {
        Usuario u = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        if (u == null) {
            return false;
        }
        String rol = u.getNombreRol();
        return Constantes.ROL_ADMIN.equals(rol) || Constantes.ROL_GERENTE.equals(rol);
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
