package controller;

import dao.InventarioDAO;
import dao.ReporteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Usuario;
import utils.Constantes;

@WebServlet(name = "ReporteServlet", urlPatterns = {"/ReporteServlet"})
public class ReporteServlet extends HttpServlet {

    private final ReporteDAO reporteDAO = new ReporteDAO();
    private final InventarioDAO inventarioDAO = new InventarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!puedeVer(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        request.setAttribute("ventasHoy", reporteDAO.ventasDelDia());
        request.setAttribute("pedidosHoy", reporteDAO.pedidosDelDia());
        request.setAttribute("productosTop", reporteDAO.productosMasVendidos());
        request.setAttribute("stockBajo", inventarioDAO.listarStockBajo());
        request.setAttribute("alertasStock", reporteDAO.contarStockBajo());
        request.getRequestDispatcher("/jsp/reportes/panel.jsp").forward(request, response);
    }

    private boolean puedeVer(HttpServletRequest request) {
        Usuario u = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        if (u == null) {
            return false;
        }
        String rol = u.getNombreRol();
        return Constantes.ROL_ADMIN.equals(rol)
                || Constantes.ROL_GERENTE.equals(rol);
    }
}
