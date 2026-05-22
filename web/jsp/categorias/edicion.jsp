<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Editar categoría</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Editar categoría</h2>
    <form action="${pageContext.request.contextPath}/CategoriaServlet" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="idCategoria" value="${categoria.idCategoria}">
        <label>Nombre</label><input type="text" name="nombre" value="${categoria.nombre}" required>
        <label>Descripción</label><textarea name="descripcion" rows="2">${categoria.descripcion}</textarea>
        <label><input type="checkbox" name="activo" ${categoria.activo ? 'checked' : ''}> Activo</label>
        <p><button type="submit" class="btn">Actualizar</button>
        <a href="${pageContext.request.contextPath}/CategoriaServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
