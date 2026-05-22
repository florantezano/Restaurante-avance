<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Nueva categoría</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Nueva categoría</h2>
    <form action="${pageContext.request.contextPath}/CategoriaServlet" method="post">
        <input type="hidden" name="accion" value="registrar">
        <label>Nombre</label><input type="text" name="nombre" required>
        <label>Descripción</label><textarea name="descripcion" rows="2"></textarea>
        <label><input type="checkbox" name="activo" checked> Activo</label>
        <p><button type="submit" class="btn">Guardar</button>
        <a href="${pageContext.request.contextPath}/CategoriaServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
