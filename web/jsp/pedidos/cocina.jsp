<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Cocina</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Pedidos en cocina</h2>
    <table>
        <tr><th>ID</th><th>Mesa</th><th>Total</th><th>Estado</th><th>Acción</th></tr>
        <c:forEach var="p" items="${lista}">
            <tr>
                <td>${p.idPedido}</td>
                <td>${p.numeroMesa > 0 ? p.numeroMesa : '-'}</td>
                <td>${p.total}</td>
                <td>${p.estado}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/PedidoServlet?accion=cambiarEstado&id=${p.idPedido}&estado=LISTO">Listo</a> |
                    <a href="${pageContext.request.contextPath}/PedidoServlet?accion=detalle&id=${p.idPedido}">Detalle</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
