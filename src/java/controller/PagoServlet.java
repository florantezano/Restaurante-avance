package controller;

import dao.PagoDAO;
import dao.PedidoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.Pago;
import model.Pedido;
import model.Usuario;
import utils.Constantes;

@WebServlet(name = "PagoServlet", urlPatterns = {"/PagoServlet"})
public class PagoServlet extends HttpServlet {

    private final PagoDAO pagoDAO = new PagoDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if ("nuevo".equals(accion)) {
            int idPedido = Integer.parseInt(request.getParameter("idPedido"));
            Pedido pedido = pedidoDAO.buscarPorId(idPedido);
            request.setAttribute("pedido", pedido);
            request.getRequestDispatcher("/jsp/pagos/registro.jsp").forward(request, response);
            return;
        }
        request.setAttribute("lista", pagoDAO.listar());
        request.getRequestDispatcher("/jsp/pagos/listado.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Usuario sesion = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);

        Pago pago = new Pago();
        pago.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        pago.setMonto(Double.parseDouble(request.getParameter("monto")));
        pago.setMetodoPago(request.getParameter("metodoPago"));
        pago.setIdUsuario(sesion.getIdUsuario());
        pago.setReferencia(request.getParameter("referencia"));

        pagoDAO.registrar(pago);
        response.sendRedirect(request.getContextPath() + "/PagoServlet?accion=listar");
    }
}
