<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Panel principal</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <jsp:include page="/jsp/includes/cabecera.jsp"/>
        <div class="container">
            <h2>Bienvenido, ${sessionScope.usuario.nombreCompleto}</h2>
            <p>Rol: <strong>${sessionScope.usuario.nombreRol}</strong></p>
            <jsp:include page="/jsp/includes/menu.jsp"/>
        </div>
    </body>
</html>
