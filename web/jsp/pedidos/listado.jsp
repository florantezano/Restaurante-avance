<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Pedidos</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Pedidos</h2>
    <a class="btn" href="${pageContext.request.contextPath}/PedidoServlet?accion=nuevo">Nuevo pedido</a>
    <table>
        <tr><th>ID</th><th>Mesa</th><th>Mesero</th><th>Total</th><th>Estado</th><th>Fecha</th><th>Acciones</th></tr>
        <c:forEach var="p" items="${lista}">
            <tr>
                <td>${p.idPedido}</td>
                <td>${p.numeroMesa > 0 ? p.numeroMesa : '-'}</td>
                <td>${p.nombreMesero}</td>
                <td>${p.total}</td>
                <td>${p.estado}</td>
                <td>${p.fechaPedido}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/PedidoServlet?accion=detalle&id=${p.idPedido}">Ver</a>
                    | <a href="${pageContext.request.contextPath}/PedidoServlet?accion=editar&id=${p.idPedido}">Editar</a>
                    | <a href="${pageContext.request.contextPath}/PedidoServlet?accion=eliminar&id=${p.idPedido}"
                       onclick="return confirm('¿Cancelar pedido?');">Cancelar</a>
                    <c:if test="${p.estado == 'ENTREGADO' && (sessionScope.usuario.nombreRol == 'Cajero' || sessionScope.usuario.nombreRol == 'Administrador')}">
                        | <a href="${pageContext.request.contextPath}/PagoServlet?accion=nuevo&idPedido=${p.idPedido}">Cobrar</a>
                    </c:if>
                    <c:if test="${p.estado == 'EN_COCINA' && sessionScope.usuario.nombreRol == 'Jefe de Cocina'}">
                        | <a href="${pageContext.request.contextPath}/PedidoServlet?accion=cambiarEstado&id=${p.idPedido}&estado=LISTO">Listo</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
