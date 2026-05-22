<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Nuevo producto</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Nuevo producto</h2>
    <form action="${pageContext.request.contextPath}/ProductoServlet" method="post">
        <input type="hidden" name="accion" value="registrar">
        <label>Nombre</label><input type="text" name="nombre" required>
        <label>Descripción</label><textarea name="descripcion" rows="2"></textarea>
        <label>Precio</label><input type="number" name="precio" step="0.01" min="0" required>
        <label>Categoría</label>
        <select name="idCategoria" required>
            <c:forEach var="c" items="${categorias}">
                <option value="${c.idCategoria}">${c.nombre}</option>
            </c:forEach>
        </select>
        <label><input type="checkbox" name="activo" checked> Activo</label>
        <p><button type="submit" class="btn">Guardar</button>
        <a href="${pageContext.request.contextPath}/ProductoServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
