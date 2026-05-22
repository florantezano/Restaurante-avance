<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Registrar usuario</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Registrar usuario</h2>
    <form action="${pageContext.request.contextPath}/UsuarioServlet" method="post">
        <input type="hidden" name="accion" value="registrar">
        <label>Nombres</label><input type="text" name="nombres" required>
        <label>Apellidos</label><input type="text" name="apellidos" required>
        <label>Usuario login</label><input type="text" name="usuarioLogin" required>
        <label>Contraseña</label><input type="password" name="password" required>
        <label>Email</label><input type="email" name="email">
        <label>Rol</label>
        <select name="idRol" required>
            <c:forEach var="r" items="${roles}">
                <option value="${r.idRol}">${r.nombre}</option>
            </c:forEach>
        </select>
        <label><input type="checkbox" name="activo" checked> Activo</label>
        <p><button type="submit" class="btn">Guardar</button>
        <a href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
