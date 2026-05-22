<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Registrar pago</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Cobrar pedido #${pedido.idPedido}</h2>
    <p>Total del pedido: <strong>${pedido.total}</strong></p>
    <form action="${pageContext.request.contextPath}/PagoServlet" method="post">
        <input type="hidden" name="idPedido" value="${pedido.idPedido}">
        <label>Monto</label><input type="number" name="monto" step="0.01" value="${pedido.total}" required>
        <label>Método de pago</label>
        <select name="metodoPago" required>
            <option value="EFECTIVO">EFECTIVO</option>
            <option value="TARJETA">TARJETA</option>
            <option value="TRANSFERENCIA">TRANSFERENCIA</option>
            <option value="YAPE">YAPE</option>
        </select>
        <label>Referencia</label><input type="text" name="referencia" placeholder="Opcional">
        <p><button type="submit" class="btn">Registrar pago</button>
        <a href="${pageContext.request.contextPath}/PagoServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
