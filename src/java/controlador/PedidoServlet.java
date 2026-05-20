package controlador;

import dao.ClienteDAO;
import dao.PedidoDAO;
import dao.PlatoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import modelo.Pedido;

@WebServlet(name = "PedidoServlet", urlPatterns = {"/PedidoServlet"})
public class PedidoServlet extends HttpServlet {

    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final PlatoDAO platoDAO = new PlatoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo" -> {
                cargarCombos(request);
                request.getRequestDispatcher("/jsp/pedidos/registro.jsp")
                        .forward(request, response);
            }
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("pedido", pedidoDAO.buscarPorId(id));
                cargarCombos(request);
                request.getRequestDispatcher("/jsp/pedidos/edicion.jsp")
                        .forward(request, response);
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                pedidoDAO.eliminar(id);
                response.sendRedirect(request.getContextPath() + "/PedidoServlet?accion=listar");
            }
            default -> {
                request.setAttribute("lista", pedidoDAO.listar());
                request.getRequestDispatcher("/jsp/pedidos/listado.jsp")
                        .forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        Pedido p = new Pedido();
        String idParam = request.getParameter("idPedido");
        if (idParam != null && !idParam.isEmpty()) {
            p.setIdPedido(Integer.parseInt(idParam));
        }
        p.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
        p.setIdPlato(Integer.parseInt(request.getParameter("idPlato")));
        p.setCantidad(Integer.parseInt(request.getParameter("cantidad")));
        p.setEstado(request.getParameter("estado"));

        if ("actualizar".equals(accion)) {
            pedidoDAO.actualizar(p);
        } else {
            pedidoDAO.insertar(p);
        }
        response.sendRedirect(request.getContextPath() + "/PedidoServlet?accion=listar");
    }

    private void cargarCombos(HttpServletRequest request) {
        request.setAttribute("clientes", clienteDAO.listar());
        request.setAttribute("platos", platoDAO.listar());
    }
}
