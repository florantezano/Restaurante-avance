<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Registrar Cliente</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Registrar Cliente</h2>
            <c:if test="${not empty error}">
                <p style="color:red;">${error}</p>
            </c:if>
            <form action="${pageContext.request.contextPath}/ClienteServlet" method="post">
                <input type="hidden" name="accion" value="registrar">
                <label>Nombre</label>
                <input type="text" name="nombre" required>
                <label>Apellido</label>
                <input type="text" name="apellido" required>
                <label>Email</label>
                <input type="email" name="email">
                <label>Teléfono</label>
                <input type="text" name="telefono">
                <label>Dirección</label>
                <input type="text" name="direccion">
                <p>
                    <button type="submit" class="btn">Guardar</button>
                    <a href="${pageContext.request.contextPath}/ClienteServlet?accion=listar">Cancelar</a>
                </p>
            </form>
        </div>
    </body>
</html>
