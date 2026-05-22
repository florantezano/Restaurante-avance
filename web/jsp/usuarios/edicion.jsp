<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Editar usuario</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Editar usuario</h2>
    <form action="${pageContext.request.contextPath}/UsuarioServlet" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="idUsuario" value="${usuario.idUsuario}">
        <label>Nombres</label><input type="text" name="nombres" value="${usuario.nombres}" required>
        <label>Apellidos</label><input type="text" name="apellidos" value="${usuario.apellidos}" required>
        <label>Usuario login</label><input type="text" name="usuarioLogin" value="${usuario.usuarioLogin}" required>
        <label>Contraseña</label><input type="password" name="password" value="${usuario.password}" required>
        <label>Email</label><input type="email" name="email" value="${usuario.email}">
        <label>Rol</label>
        <select name="idRol" required>
            <c:forEach var="r" items="${roles}">
                <option value="${r.idRol}" ${r.idRol == usuario.idRol ? 'selected' : ''}>${r.nombre}</option>
            </c:forEach>
        </select>
        <label><input type="checkbox" name="activo" ${usuario.activo ? 'checked' : ''}> Activo</label>
        <p><button type="submit" class="btn">Actualizar</button>
        <a href="${pageContext.request.contextPath}/UsuarioServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
