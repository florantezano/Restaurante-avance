package controller;

import dao.InventarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Usuario;
import utils.Constantes;

@WebServlet(name = "InventarioServlet", urlPatterns = {"/InventarioServlet"})
public class InventarioServlet extends HttpServlet {

    private final InventarioDAO dao = new InventarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!puedeGestionar(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        String accion = request.getParameter("accion");
        if ("movimiento".equals(accion)) {
            request.setAttribute("lista", dao.listar());
            request.getRequestDispatcher("/jsp/inventario/movimiento.jsp").forward(request, response);
            return;
        }
        request.setAttribute("lista", dao.listar());
        request.setAttribute("stockBajo", dao.listarStockBajo());
        request.getRequestDispatcher("/jsp/inventario/listado.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Usuario u = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        int idProducto = Integer.parseInt(request.getParameter("idProducto"));
        String tipo = request.getParameter("tipo");
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));
        String motivo = request.getParameter("motivo");
        dao.registrarMovimiento(idProducto, tipo, cantidad, motivo,
                u != null ? u.getIdUsuario() : 0);
        response.sendRedirect(request.getContextPath() + "/InventarioServlet?accion=listar");
    }

    private boolean puedeGestionar(HttpServletRequest request) {
        Usuario u = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        if (u == null) {
            return false;
        }
        String rol = u.getNombreRol();
        return Constantes.ROL_ADMIN.equals(rol)
                || Constantes.ROL_ALMACEN.equals(rol)
                || Constantes.ROL_GERENTE.equals(rol);
    }
}
