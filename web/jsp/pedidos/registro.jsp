<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Registrar Pedido</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Registrar Pedido</h2>
            <form action="${pageContext.request.contextPath}/PedidoServlet" method="post">
                <input type="hidden" name="accion" value="registrar">
                <label>Cliente</label>
                <select name="idCliente" required>
                    <option value="">-- Seleccione --</option>
                    <c:forEach var="c" items="${clientes}">
                        <option value="${c.idCliente}">${c.nombre} ${c.apellido}</option>
                    </c:forEach>
                </select>
                <label>Plato</label>
                <select name="idPlato" required>
                    <option value="">-- Seleccione --</option>
                    <c:forEach var="pl" items="${platos}">
                        <option value="${pl.idPlato}">${pl.nombre} - $${pl.precio}</option>
                    </c:forEach>
                </select>
                <label>Cantidad</label>
                <input type="number" name="cantidad" min="1" value="1" required>
                <label>Estado</label>
                <select name="estado">
                    <option value="PENDIENTE">PENDIENTE</option>
                    <option value="EN_PREPARACION">EN_PREPARACION</option>
                    <option value="ENTREGADO">ENTREGADO</option>
                    <option value="CANCELADO">CANCELADO</option>
                </select>
                <p>
                    <button type="submit" class="btn">Guardar</button>
                    <a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar">Cancelar</a>
                </p>
            </form>
        </div>
    </body>
</html>
