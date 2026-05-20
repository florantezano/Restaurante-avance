<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Listado de Platos</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container">
            <h2>Listado de Platos</h2>
            <a class="btn" href="${pageContext.request.contextPath}/PlatoServlet?accion=nuevo">Nuevo plato</a>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Categoría</th>
                    <th>Precio</th>
                    <th>Disponible</th>
                    <th>Acciones</th>
                </tr>
                <c:forEach var="p" items="${lista}">
                    <tr>
                        <td>${p.idPlato}</td>
                        <td>${p.nombre}</td>
                        <td>${p.categoria}</td>
                        <td>${p.precio}</td>
                        <td>${p.disponible ? 'Sí' : 'No'}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/PlatoServlet?accion=editar&id=${p.idPlato}">Editar</a> |
                            <a href="${pageContext.request.contextPath}/PlatoServlet?accion=eliminar&id=${p.idPlato}"
                               onclick="return confirm('¿Eliminar este plato?');">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <p><a href="${pageContext.request.contextPath}/index.jsp">← Inicio</a></p>
        </div>
    </body>
</html>
