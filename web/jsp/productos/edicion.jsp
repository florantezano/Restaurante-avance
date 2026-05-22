<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Editar producto</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Editar producto</h2>
    <form action="${pageContext.request.contextPath}/ProductoServlet" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="idProducto" value="${producto.idProducto}">
        <label>Nombre</label><input type="text" name="nombre" value="${producto.nombre}" required>
        <label>Descripción</label><textarea name="descripcion" rows="2">${producto.descripcion}</textarea>
        <label>Precio</label><input type="number" name="precio" step="0.01" value="${producto.precio}" required>
        <label>Categoría</label>
        <select name="idCategoria" required>
            <c:forEach var="c" items="${categorias}">
                <option value="${c.idCategoria}" ${c.idCategoria == producto.idCategoria ? 'selected' : ''}>${c.nombre}</option>
            </c:forEach>
        </select>
        <label><input type="checkbox" name="activo" ${producto.activo ? 'checked' : ''}> Activo</label>
        <p><button type="submit" class="btn">Actualizar</button>
        <a href="${pageContext.request.contextPath}/ProductoServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
