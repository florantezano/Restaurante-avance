<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Sistema Restaurante</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <body>
        <div class="container menu">
            <h1>Sistema de Gestión - Restaurante</h1>
            <p>Entrega 2 - MVC (Servlets + JSP + DAO + MySQL)</p>
            <ul>
                <li><a href="${pageContext.request.contextPath}/ClienteServlet?accion=listar">Gestión de Clientes</a></li>
                <li><a href="${pageContext.request.contextPath}/PlatoServlet?accion=listar">Gestión de Platos</a></li>
                <li><a href="${pageContext.request.contextPath}/PedidoServlet?accion=listar">Gestión de Pedidos</a></li>
            </ul>
        </div>
    </body>
</html>
