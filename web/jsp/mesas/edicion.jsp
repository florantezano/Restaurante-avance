<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Editar mesa</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"></head>
<body>
<div class="container">
    <h2>Editar mesa</h2>
    <form action="${pageContext.request.contextPath}/MesaServlet" method="post">
        <input type="hidden" name="accion" value="actualizar">
        <input type="hidden" name="idMesa" value="${mesa.idMesa}">
        <label>Número</label><input type="number" name="numero" value="${mesa.numero}" required>
        <label>Capacidad</label><input type="number" name="capacidad" value="${mesa.capacidad}" required>
        <label>Estado</label>
        <select name="estado">
            <option value="LIBRE" ${mesa.estado == 'LIBRE' ? 'selected' : ''}>LIBRE</option>
            <option value="OCUPADA" ${mesa.estado == 'OCUPADA' ? 'selected' : ''}>OCUPADA</option>
            <option value="RESERVADA" ${mesa.estado == 'RESERVADA' ? 'selected' : ''}>RESERVADA</option>
            <option value="MANTENIMIENTO" ${mesa.estado == 'MANTENIMIENTO' ? 'selected' : ''}>MANTENIMIENTO</option>
        </select>
        <label>Ubicación</label><input type="text" name="ubicacion" value="${mesa.ubicacion}">
        <p><button type="submit" class="btn">Actualizar</button>
        <a href="${pageContext.request.contextPath}/MesaServlet?accion=listar">Cancelar</a></p>
    </form>
</div>
</body>
</html>
