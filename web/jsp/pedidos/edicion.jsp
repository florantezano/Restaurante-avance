<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Editar pedido</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Editar pedido #${pedido.idPedido}</h2>
    <c:if test="${not empty error}">
        <p class="alert-error">${error}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/PedidoServlet" method="post">
        <input type="hidden" name="accion" value="editar">
        <input type="hidden" name="idPedido" value="${pedido.idPedido}">
        <input type="hidden" name="idUsuario" value="${pedido.idUsuario}">
        <label>Mesa</label>
        <select name="idMesa">
            <option value="">-- Sin mesa --</option>
            <c:forEach var="m" items="${mesas}">
                <option value="${m.idMesa}" ${m.idMesa == pedido.idMesa ? 'selected' : ''}>
                    Mesa ${m.numero}
                </option>
            </c:forEach>
        </select>
        <label>Estado</label>
        <select name="estado" required>
            <option value="PENDIENTE" ${pedido.estado == 'PENDIENTE' ? 'selected' : ''}>PENDIENTE</option>
            <option value="EN_COCINA" ${pedido.estado == 'EN_COCINA' ? 'selected' : ''}>EN_COCINA</option>
            <option value="LISTO" ${pedido.estado == 'LISTO' ? 'selected' : ''}>LISTO</option>
            <option value="ENTREGADO" ${pedido.estado == 'ENTREGADO' ? 'selected' : ''}>ENTREGADO</option>
            <option value="PAGADO" ${pedido.estado == 'PAGADO' ? 'selected' : ''}>PAGADO</option>
            <option value="CANCELADO" ${pedido.estado == 'CANCELADO' ? 'selected' : ''}>CANCELADO</option>
        </select>
        <label>Total</label>
        <input type="number" name="total" step="0.01" value="${pedido.total}" required>
        <label>Observaciones</label>
        <input type="text" name="observaciones" value="${pedido.observaciones}">
        <p><button type="submit" class="btn">Guardar</button>
        <a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
