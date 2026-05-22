<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Iniciar sesión - Restaurante</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body class="login-page">
        <div class="container login-box">
            <h1>Sistema de Gestión</h1>
            <p class="subtitle">Pedidos, ventas e inventario</p>
            <% if (request.getAttribute("error") != null) { %>
                <p class="alert-error"><%= request.getAttribute("error") %></p>
            <% } %>
            <form action="${pageContext.request.contextPath}/LoginServlet" method="post">
                <label>Usuario</label>
                <input type="text" name="usuario" required autofocus placeholder="admin">
                <label>Contraseña</label>
                <input type="password" name="password" required placeholder="admin123">
                <button type="submit" class="btn btn-block">Ingresar</button>
            </form>
            
        </div>
    </body>
</html>
