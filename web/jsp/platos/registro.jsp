<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Registrar Plato</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Registrar Plato</h2>
            <form action="${pageContext.request.contextPath}/PlatoServlet" method="post">
                <input type="hidden" name="accion" value="registrar">
                <label>Nombre</label>
                <input type="text" name="nombre" required>
                <label>Descripción</label>
                <textarea name="descripcion" rows="3"></textarea>
                <label>Precio</label>
                <input type="number" name="precio" step="0.01" min="0" required>
                <label>Categoría</label>
                <input type="text" name="categoria">
                <label>
                    <input type="checkbox" name="disponible" checked> Disponible
                </label>
                <p>
                    <button type="submit" class="btn">Guardar</button>
                    <a href="${pageContext.request.contextPath}/PlatoServlet?accion=listar">Cancelar</a>
                </p>
            </form>
        </div>
    </body>
</html>
