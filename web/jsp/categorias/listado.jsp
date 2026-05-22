<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Categorías</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Categorías de productos</h2>
    <a class="btn" href="${pageContext.request.contextPath}/CategoriaServlet?accion=nuevo">Nueva categoría</a>
    <table>
        <tr><th>ID</th><th>Nombre</th><th>Descripción</th><th>Activo</th><th>Acciones</th></tr>
        <c:forEach var="c" items="${lista}">
            <tr>
                <td>${c.idCategoria}</td><td>${c.nombre}</td><td>${c.descripcion}</td>
                <td>${c.activo ? 'Sí' : 'No'}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/CategoriaServlet?accion=editar&id=${c.idCategoria}">Editar</a> |
                    <a href="${pageContext.request.contextPath}/CategoriaServlet?accion=eliminar&id=${c.idCategoria}"
                       onclick="return confirm('¿Desactivar?');">Desactivar</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
