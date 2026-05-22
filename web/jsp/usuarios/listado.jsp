<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Usuarios</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Usuarios del sistema</h2>
    <a class="btn" href="${pageContext.request.contextPath}/UsuarioServlet?accion=nuevo">Nuevo usuario</a>
    <table>
        <tr><th>ID</th><th>Nombre</th><th>Login</th><th>Rol</th><th>Activo</th><th>Acciones</th></tr>
        <c:forEach var="u" items="${lista}">
            <tr>
                <td>${u.idUsuario}</td>
                <td>${u.nombreCompleto}</td>
                <td>${u.usuarioLogin}</td>
                <td>${u.nombreRol}</td>
                <td>${u.activo ? 'Sí' : 'No'}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/UsuarioServlet?accion=editar&id=${u.idUsuario}">Editar</a> |
                    <a href="${pageContext.request.contextPath}/UsuarioServlet?accion=eliminar&id=${u.idUsuario}"
                       onclick="return confirm('¿Desactivar usuario?');">Desactivar</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
