package controller;

import dao.InventarioDAO;
import dao.MesaDAO;
import dao.PedidoDAO;
import dao.ProductoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.DetallePedido;
import model.Pedido;
import model.Producto;
import model.Usuario;
import utils.Constantes;

/**
 * Controlador MVC - Pedidos.
 * GET: listar | nuevo | editar | eliminar | detalle | cambiarEstado
 * POST: registrar | editar
 * Vista: /jsp/pedidos/*.jsp
 */
@WebServlet(name = "PedidoServlet", urlPatterns = {"/PedidoServlet"})
public class PedidoServlet extends HttpServlet {

    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final MesaDAO mesaDAO = new MesaDAO();
    private final InventarioDAO inventarioDAO = new InventarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = obtenerAccion(request);
        switch (accion) {
            case "nuevo" -> {
                cargarCombos(request);
                forward(request, response, "/jsp/pedidos/registro.jsp");
            }
            case "editar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("pedido", pedidoDAO.buscarPorId(id));
                request.setAttribute("mesas", mesaDAO.listar());
                forward(request, response, "/jsp/pedidos/edicion.jsp");
            }
            case "eliminar" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                pedidoDAO.eliminar(id);
                redirect(request, response, "/PedidoServlet?accion=listar");
            }
            case "detalle" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("pedido", pedidoDAO.buscarPorId(id));
                forward(request, response, "/jsp/pedidos/detalle.jsp");
            }
            case "cambiarEstado" -> {
                int id = Integer.parseInt(request.getParameter("id"));
                String estado = request.getParameter("estado");
                pedidoDAO.actualizarEstado(id, estado);
                String referer = request.getHeader("Referer");
                if (referer != null) {
                    response.sendRedirect(referer);
                } else {
                    redirect(request, response, "/PedidoServlet?accion=listar");
                }
            }
            case "cocina" -> {
                request.setAttribute("lista", pedidoDAO.listarPorEstado("EN_COCINA"));
                forward(request, response, "/jsp/pedidos/cocina.jsp");
            }
            default -> {
                request.setAttribute("lista", pedidoDAO.listar());
                forward(request, response, "/jsp/pedidos/listado.jsp");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Usuario sesion = (Usuario) request.getSession().getAttribute(Constantes.SESSION_USUARIO);
        if (sesion == null) {
            redirect(request, response, "/login.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        if (esEdicion(accion)) {
            procesarEdicion(request, response);
            return;
        }
        procesarRegistro(request, response, sesion);
    }

    private void procesarRegistro(HttpServletRequest request, HttpServletResponse response,
            Usuario sesion) throws ServletException, IOException {
        Pedido pedido = mapearPedidoDesdeRequest(request, sesion);
        int idProducto = Integer.parseInt(request.getParameter("idProducto"));
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));

        Producto producto = productoDAO.buscarPorId(idProducto);
        if (producto == null || !producto.isActivo()) {
            request.setAttribute("error", "Producto no válido.");
            cargarCombos(request);
            forward(request, response, "/jsp/pedidos/registro.jsp");
            return;
        }
        if (producto.getStockActual() < cantidad) {
            request.setAttribute("error", "Stock insuficiente para este producto.");
            cargarCombos(request);
            forward(request, response, "/jsp/pedidos/registro.jsp");
            return;
        }

        DetallePedido detalle = new DetallePedido();
        detalle.setIdProducto(idProducto);
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(producto.getPrecio() * cantidad);

        if (pedidoDAO.registrar(pedido, detalle)) {
            pedidoDAO.actualizarEstado(pedido.getIdPedido(), "EN_COCINA");
            inventarioDAO.registrarMovimiento(idProducto, "SALIDA", cantidad,
                    "Venta pedido #" + pedido.getIdPedido(), sesion.getIdUsuario());
            redirect(request, response, "/PedidoServlet?accion=listar");
        } else {
            request.setAttribute("error", "No se pudo registrar el pedido.");
            cargarCombos(request);
            forward(request, response, "/jsp/pedidos/registro.jsp");
        }
    }

    private void procesarEdicion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(Integer.parseInt(request.getParameter("idPedido")));
        String idMesa = request.getParameter("idMesa");
        if (idMesa != null && !idMesa.isEmpty()) {
            pedido.setIdMesa(Integer.parseInt(idMesa));
        }
        pedido.setIdUsuario(Integer.parseInt(request.getParameter("idUsuario")));
        pedido.setEstado(request.getParameter("estado"));
        pedido.setTotal(Double.parseDouble(request.getParameter("total")));
        pedido.setObservaciones(request.getParameter("observaciones"));

        if (pedidoDAO.editar(pedido)) {
            redirect(request, response, "/PedidoServlet?accion=listar");
        } else {
            request.setAttribute("error", "No se pudo actualizar el pedido.");
            request.setAttribute("pedido", pedidoDAO.buscarPorId(pedido.getIdPedido()));
            cargarCombos(request);
            forward(request, response, "/jsp/pedidos/edicion.jsp");
        }
    }

    private Pedido mapearPedidoDesdeRequest(HttpServletRequest request, Usuario sesion) {
        Pedido pedido = new Pedido();
        String idMesa = request.getParameter("idMesa");
        if (idMesa != null && !idMesa.isEmpty()) {
            pedido.setIdMesa(Integer.parseInt(idMesa));
        }
        pedido.setIdUsuario(sesion.getIdUsuario());
        pedido.setEstado("PENDIENTE");
        pedido.setObservaciones(request.getParameter("observaciones"));
        return pedido;
    }

    private void cargarCombos(HttpServletRequest request) {
        request.setAttribute("mesas", mesaDAO.listarLibres());
        request.setAttribute("productos", productoDAO.listarActivos());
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
