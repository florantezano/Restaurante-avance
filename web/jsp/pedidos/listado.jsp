<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Listado de Pedidos</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Listado de Pedidos</h2>
            <a class="btn" href="${pageContext.request.contextPath}/PedidoServlet?accion=nuevo">Nuevo pedido</a>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Cliente</th>
                    <th>Plato</th>
                    <th>Cantidad</th>
                    <th>Total</th>
                    <th>Estado</th>
                    <th>Fecha</th>
                    <th>Acciones</th>
                </tr>
                <c:forEach var="p" items="${lista}">
                    <tr>
                        <td>${p.idPedido}</td>
                        <td>${p.nombreCliente}</td>
                        <td>${p.nombrePlato}</td>
                        <td>${p.cantidad}</td>
                        <td>${p.total}</td>
                        <td>${p.estado}</td>
                        <td>${p.fechaPedido}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/PedidoServlet?accion=editar&id=${p.idPedido}">Editar</a> |
                            <a href="${pageContext.request.contextPath}/PedidoServlet?accion=eliminar&id=${p.idPedido}"
                               onclick="return confirm('¿Eliminar este pedido?');">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <p><a href="${pageContext.request.contextPath}/index.jsp">← Inicio</a></p>
        </div>
    </body>
</html>
