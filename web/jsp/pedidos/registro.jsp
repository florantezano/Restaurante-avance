<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Nuevo pedido</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Registrar pedido</h2>
    <c:if test="${not empty error}">
        <p class="alert-error">${error}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/PedidoServlet" method="post">
        <label>Mesa (opcional)</label>
        <select name="idMesa">
            <option value="">-- Sin mesa / para llevar --</option>
            <c:forEach var="m" items="${mesas}">
                <option value="${m.idMesa}">Mesa ${m.numero} - ${m.ubicacion}</option>
            </c:forEach>
        </select>
        <label>Producto</label>
        <select name="idProducto" required>
            <option value="">-- Seleccione --</option>
            <c:forEach var="pr" items="${productos}">
                <option value="${pr.idProducto}">${pr.nombre} - $${pr.precio} (stock: ${pr.stockActual})</option>
            </c:forEach>
        </select>
        <label>Cantidad</label><input type="number" name="cantidad" min="1" value="1" required>
        <label>Observaciones</label><input type="text" name="observaciones">
        <p><button type="submit" class="btn">Registrar pedido</button>
        <a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
