<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Movimiento inventario</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Registrar movimiento de inventario</h2>
    <form action="${pageContext.request.contextPath}/InventarioServlet" method="post">
        <label>Producto</label>
        <select name="idProducto" required>
            <c:forEach var="i" items="${lista}">
                <option value="${i.idProducto}">${i.nombre} (stock: ${i.stockActual})</option>
            </c:forEach>
        </select>
        <label>Tipo</label>
        <select name="tipo" required>
            <option value="ENTRADA">ENTRADA</option>
            <option value="SALIDA">SALIDA</option>
            <option value="AJUSTE">AJUSTE</option>
        </select>
        <label>Cantidad</label><input type="number" name="cantidad" min="1" required>
        <label>Motivo</label><input type="text" name="motivo" required>
        <p><button type="submit" class="btn">Registrar</button>
        <a href="${pageContext.request.contextPath}/InventarioServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
