<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Productos</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Productos del menú</h2>
    <a class="btn" href="${pageContext.request.contextPath}/ProductoServlet?accion=nuevo">Nuevo producto</a>
    <table>
        <tr><th>ID</th><th>Nombre</th><th>Categoría</th><th>Precio</th><th>Stock</th><th>Activo</th><th>Acciones</th></tr>
        <c:forEach var="p" items="${lista}">
            <tr>
                <td>${p.idProducto}</td><td>${p.nombre}</td><td>${p.nombreCategoria}</td>
                <td>${p.precio}</td><td>${p.stockActual}</td><td>${p.activo ? 'Sí' : 'No'}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/ProductoServlet?accion=editar&id=${p.idProducto}">Editar</a> |
                    <a href="${pageContext.request.contextPath}/ProductoServlet?accion=eliminar&id=${p.idProducto}"
                       onclick="return confirm('¿Desactivar?');">Desactivar</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
