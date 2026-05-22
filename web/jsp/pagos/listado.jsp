<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Pagos</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Registro de pagos</h2>
    <table>
        <tr><th>ID</th><th>Pedido</th><th>Monto</th><th>Método</th><th>Cajero</th><th>Fecha</th></tr>
        <c:forEach var="pg" items="${lista}">
            <tr>
                <td>${pg.idPago}</td>
                <td>${pg.idPedido}</td>
                <td>${pg.monto}</td>
                <td>${pg.metodoPago}</td>
                <td>${pg.nombreCajero}</td>
                <td>${pg.fechaPago}</td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
