<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Plato</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Editar Plato</h2>
            <form action="${pageContext.request.contextPath}/PlatoServlet" method="post">
                <input type="hidden" name="accion" value="actualizar">
                <input type="hidden" name="idPlato" value="${plato.idPlato}">
                <label>Nombre</label>
                <input type="text" name="nombre" value="${plato.nombre}" required>
                <label>Descripción</label>
                <textarea name="descripcion" rows="3">${plato.descripcion}</textarea>
                <label>Precio</label>
                <input type="number" name="precio" step="0.01" min="0" value="${plato.precio}" required>
                <label>Categoría</label>
                <input type="text" name="categoria" value="${plato.categoria}">
                <label>
                    <input type="checkbox" name="disponible" ${plato.disponible ? 'checked' : ''}> Disponible
                </label>
                <p>
                    <button type="submit" class="btn">Actualizar</button>
                    <a href="${pageContext.request.contextPath}/PlatoServlet?accion=listar">Cancelar</a>
                </p>
            </form>
        </div>
    </body>
</html>
