package controller;

import dao.CategoriaDAO;
import dao.ProductoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Producto;
import model.Usuario;
import utils.Constantes;

/**
 * Controlador MVC - Productos.
 * GET: listar | nuevo | editar | eliminar
 * POST: registrar | editar
 * Vista: /jsp/productos/*.jsp
 */
@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    private final ProductoDAO productoDAO = new ProductoDAO();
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
            case "nuevo" -> {
                request.setAttribute("categorias", categoriaDAO.listarActivas());
                forward(request, response, "/jsp/productos/registro.jsp");
            }
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("producto", productoDAO.buscarPorId(id));
                request.setAttribute("categorias", categoriaDAO.listarActivas());
                forward(request, response, "/jsp/productos/edicion.jsp");
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                productoDAO.eliminar(id);
                redirect(request, response, "/ProductoServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", productoDAO.listar());
                forward(request, response, "/jsp/productos/listado.jsp");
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

        Producto producto = mapearDesdeRequest(request);
        String accion = request.getParameter("accion");

        if (esEdicion(accion)) {
            productoDAO.editar(producto);
        } else {
            productoDAO.registrar(producto);
        }
        redirect(request, response, "/ProductoServlet?accion=listar");
    }

    private Producto mapearDesdeRequest(HttpServletRequest request) {
        Producto p = new Producto();
        String idParam = request.getParameter("idProducto");
        if (idParam != null && !idParam.isEmpty()) {
            p.setIdProducto(Integer.parseInt(idParam));
        }
        p.setNombre(request.getParameter("nombre"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setPrecio(Double.parseDouble(request.getParameter("precio")));
        p.setIdCategoria(Integer.parseInt(request.getParameter("idCategoria")));
        p.setActivo("on".equals(request.getParameter("activo"))
                || "1".equals(request.getParameter("activo")));
        return p;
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
