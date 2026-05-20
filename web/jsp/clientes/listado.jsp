<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Listado de Clientes</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Listado de Clientes</h2>
            <c:if test="${not empty param.error}">
                <p style="color:red;">${param.error}</p>
            </c:if>
            <a class="btn" href="${pageContext.request.contextPath}/ClienteServlet?accion=nuevo">Nuevo cliente</a>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Apellido</th>
                    <th>Email</th>
                    <th>Teléfono</th>
                    <th>Acciones</th>
                </tr>
                <c:forEach var="c" items="${lista}">
                    <tr>
                        <td>${c.idCliente}</td>
                        <td>${c.nombre}</td>
                        <td>${c.apellido}</td>
                        <td>${c.email}</td>
                        <td>${c.telefono}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/ClienteServlet?accion=editar&id=${c.idCliente}">Editar</a> |
                            <a href="${pageContext.request.contextPath}/ClienteServlet?accion=eliminar&id=${c.idCliente}"
                               onclick="return confirm('¿Eliminar este cliente?');">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <p><a href="${pageContext.request.contextPath}/index.jsp">← Inicio</a></p>
        </div>
    </body>
</html>
