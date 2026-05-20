<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Pedido</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Editar Pedido #${pedido.idPedido}</h2>
            <form action="${pageContext.request.contextPath}/PedidoServlet" method="post">
                <input type="hidden" name="accion" value="actualizar">
                <input type="hidden" name="idPedido" value="${pedido.idPedido}">
                <label>Cliente</label>
                <select name="idCliente" required>
                    <c:forEach var="c" items="${clientes}">
                        <option value="${c.idCliente}" ${c.idCliente == pedido.idCliente ? 'selected' : ''}>
                            ${c.nombre} ${c.apellido}
                        </option>
                    </c:forEach>
                </select>
                <label>Plato</label>
                <select name="idPlato" required>
                    <c:forEach var="pl" items="${platos}">
                        <option value="${pl.idPlato}" ${pl.idPlato == pedido.idPlato ? 'selected' : ''}>
                            ${pl.nombre} - $${pl.precio}
                        </option>
                    </c:forEach>
                </select>
                <label>Cantidad</label>
                <input type="number" name="cantidad" min="1" value="${pedido.cantidad}" required>
                <label>Estado</label>
                <select name="estado">
                    <option value="PENDIENTE" ${pedido.estado == 'PENDIENTE' ? 'selected' : ''}>PENDIENTE</option>
                    <option value="EN_PREPARACION" ${pedido.estado == 'EN_PREPARACION' ? 'selected' : ''}>EN_PREPARACION</option>
                    <option value="ENTREGADO" ${pedido.estado == 'ENTREGADO' ? 'selected' : ''}>ENTREGADO</option>
                    <option value="CANCELADO" ${pedido.estado == 'CANCELADO' ? 'selected' : ''}>CANCELADO</option>
                </select>
                <p>
                    <button type="submit" class="btn">Actualizar</button>
                    <a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar">Cancelar</a>
                </p>
            </form>
        </div>
    </body>
</html>
