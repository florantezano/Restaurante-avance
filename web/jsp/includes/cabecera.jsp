<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header class="top-bar">
    <span class="brand">Restaurante MVC</span>
    <c:if test="${not empty sessionScope.usuario}">
        <span class="user-info">${sessionScope.usuario.nombreCompleto} (${sessionScope.usuario.nombreRol})</span>
        <a href="${pageContext.request.contextPath}/LoginServlet?accion=logout">Cerrar sesión</a>
    </c:if>
</header>
