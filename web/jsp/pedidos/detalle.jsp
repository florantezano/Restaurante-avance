<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Detalle pedido</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Pedido #${pedido.idPedido}</h2>
    <p>Mesa: ${pedido.numeroMesa > 0 ? pedido.numeroMesa : 'N/A'} | Mesero: ${pedido.nombreMesero}</p>
    <p>Estado: <strong>${pedido.estado}</strong> | Total: ${pedido.total}</p>
    <table>
        <tr><th>Producto</th><th>Cantidad</th><th>P. unit.</th><th>Subtotal</th><th>Estado</th></tr>
        <c:forEach var="d" items="${pedido.detalles}">
            <tr>
                <td>${d.nombreProducto}</td>
                <td>${d.cantidad}</td>
                <td>${d.precioUnitario}</td>
                <td>${d.subtotal}</td>
                <td>${d.estadoItem}</td>
            </tr>
        </c:forEach>
    </table>
    <p>
        <c:if test="${pedido.estado == 'EN_COCINA'}">
            <a class="btn" href="${pageContext.request.contextPath}/PedidoServlet?accion=cambiarEstado&id=${pedido.idPedido}&estado=LISTO">Marcar LISTO</a>
        </c:if>
        <c:if test="${pedido.estado == 'LISTO'}">
            <a class="btn" href="${pageContext.request.contextPath}/PedidoServlet?accion=cambiarEstado&id=${pedido.idPedido}&estado=ENTREGADO">Marcar ENTREGADO</a>
        </c:if>
        <a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar">← Volver</a>
    </p>
</div>
</body>
</html>
