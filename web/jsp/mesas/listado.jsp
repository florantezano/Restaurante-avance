<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Mesas</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<jsp:include page="/jsp/includes/cabecera.jsp"/>
<div class="container">
    <h2>Mesas del restaurante</h2>
    <c:if test="${sessionScope.usuario.nombreRol == 'Administrador'}">
        <a class="btn" href="${pageContext.request.contextPath}/MesaServlet?accion=nuevo">Nueva mesa</a>
    </c:if>
    <table>
        <tr><th>Número</th><th>Capacidad</th><th>Estado</th><th>Ubicación</th><th>Acciones</th></tr>
        <c:forEach var="m" items="${lista}">
            <tr>
                <td>${m.numero}</td><td>${m.capacidad}</td>
                <td><span class="badge estado-${m.estado}">${m.estado}</span></td>
                <td>${m.ubicacion}</td>
                <td>
                    <c:if test="${sessionScope.usuario.nombreRol == 'Administrador'}">
                        <a href="${pageContext.request.contextPath}/MesaServlet?accion=editar&id=${m.idMesa}">Editar</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="${pageContext.request.contextPath}/dashboard.jsp">← Panel</a></p>
</div>
</body>
</html>
