<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Cliente</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Editar Cliente</h2>
            <form action="${pageContext.request.contextPath}/ClienteServlet" method="post">
                <input type="hidden" name="accion" value="actualizar">
                <input type="hidden" name="idCliente" value="${cliente.idCliente}">
                <label>Nombre</label>
                <input type="text" name="nombre" value="${cliente.nombre}" required>
                <label>Apellido</label>
                <input type="text" name="apellido" value="${cliente.apellido}" required>
                <label>Email</label>
                <input type="email" name="email" value="${cliente.email}">
                <label>Teléfono</label>
                <input type="text" name="telefono" value="${cliente.telefono}">
                <label>Dirección</label>
                <input type="text" name="direccion" value="${cliente.direccion}">
                <p>
                    <button type="submit" class="btn">Actualizar</button>
                    <a href="${pageContext.request.contextPath}/ClienteServlet?accion=listar">Cancelar</a>
                </p>
            </form>
        </div>
    </body>
</html>
