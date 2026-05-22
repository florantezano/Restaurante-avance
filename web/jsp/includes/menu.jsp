<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="rol" value="${sessionScope.usuario.nombreRol}"/>

<ul class="menu-modulos">
    <c:if test="${rol == 'Administrador'}">
        <li><a href="${ctx}/UsuarioServlet?accion=listar">Usuarios</a></li>
    </c:if>
    <c:if test="${rol == 'Administrador' || rol == 'Gerente'}">
        <li><a href="${ctx}/CategoriaServlet?accion=listar">Categorías</a></li>
        <li><a href="${ctx}/ProductoServlet?accion=listar">Productos</a></li>
        <li><a href="${ctx}/ReporteServlet">Reportes</a></li>
    </c:if>
    <c:if test="${rol == 'Administrador' || rol == 'Encargado de Almacén' || rol == 'Gerente'}">
        <li><a href="${ctx}/InventarioServlet?accion=listar">Inventario</a></li>
    </c:if>
    <c:if test="${rol == 'Administrador' || rol == 'Mesero' || rol == 'Gerente'}">
        <li><a href="${ctx}/MesaServlet?accion=listar">Mesas</a></li>
        <li><a href="${ctx}/PedidoServlet?accion=listar">Pedidos</a></li>
        <li><a href="${ctx}/PedidoServlet?accion=nuevo">Nuevo pedido</a></li>
    </c:if>
    <c:if test="${rol == 'Jefe de Cocina'}">
        <li><a href="${ctx}/PedidoServlet?accion=cocina">Pedidos en cocina</a></li>
    </c:if>
    <c:if test="${rol == 'Cajero' || rol == 'Administrador'}">
        <li><a href="${ctx}/PagoServlet?accion=listar">Pagos</a></li>
    </c:if>
</ul>
