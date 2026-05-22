<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Inventario</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Inventario</h2>
    <a class="btn" href="${pageContext.request.contextPath}/InventarioServlet?accion=movimiento">Registrar movimiento</a>
    <c:if test="${not empty stockBajo}">
        <p class="alert-warning">Hay productos con stock bajo.</p>
    </c:if>
    <table>
        <tr><th>Producto</th><th>Stock actual</th><th>Stock mínimo</th><th>Última actualización</th></tr>
        <c:forEach var="i" items="${lista}">
            <tr class="${i.stockActual <= i.stockMinimo ? 'row-warning' : ''}">
                <td>${i.nombre}</td>
                <td>${i.stockActual}</td>
                <td>${i.stockMinimo}</td>
                <td>${i.ultimaActualizacion}</td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
