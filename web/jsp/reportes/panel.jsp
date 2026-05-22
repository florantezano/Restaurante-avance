<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Reportes</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Panel de reportes</h2>
    <div class="cards">
        <div class="card"><h3>Ventas hoy</h3><p class="big">$${ventasHoy}</p></div>
        <div class="card"><h3>Pedidos hoy</h3><p class="big">${pedidosHoy}</p></div>
        <div class="card"><h3>Alertas stock</h3><p class="big">${alertasStock}</p></div>
    </div>
    <h3>Productos más vendidos</h3>
    <table>
        <tr><th>Producto</th><th>Unidades vendidas</th></tr>
        <c:forEach var="item" items="${productosTop}">
            <tr><td>${item.nombre}</td><td>${item.total}</td></tr>
        </c:forEach>
    </table>
    <h3>Stock bajo</h3>
    <table>
        <tr><th>Producto</th><th>Stock</th><th>Mínimo</th></tr>
        <c:forEach var="s" items="${stockBajo}">
            <tr class="row-warning">
                <td>${s.nombre}</td><td>${s.stockActual}</td><td>${s.stockMinimo}</td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
