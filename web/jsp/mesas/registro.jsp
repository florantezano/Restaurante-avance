<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Nueva mesa</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Nueva mesa</h2>
    <form action="${pageContext.request.contextPath}/MesaServlet" method="post">
        <input type="hidden" name="accion" value="registrar">
        <label>Número</label><input type="number" name="numero" min="1" required>
        <label>Capacidad</label><input type="number" name="capacidad" min="1" value="4" required>
        <label>Estado</label>
        <select name="estado">
            <option value="LIBRE">LIBRE</option>
            <option value="OCUPADA">OCUPADA</option>
            <option value="RESERVADA">RESERVADA</option>
            <option value="MANTENIMIENTO">MANTENIMIENTO</option>
        </select>
        <label>Ubicación</label><input type="text" name="ubicacion">
        <p><button type="submit" class="btn">Guardar</button>
        <a href="${pageContext.request.contextPath}/MesaServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
