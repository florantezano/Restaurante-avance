# Sistema web de gestión de pedidos, ventas e inventario para restaurantes

Proyecto universitario con **Java Web**, **JSP**, **Servlets**, **JDBC**, **MySQL**, **Apache Tomcat 10**, **NetBeans 19** y arquitectura **MVC** (sin Spring Boot).

## Módulos

| Módulo | Tablas SQL | Servlet |
|--------|------------|---------|
| Usuarios | `rol`, `usuario` | `UsuarioServlet` |
| Categorías | `categoria` | `CategoriaServlet` |
| Productos | `producto`, `inventario` | `ProductoServlet` |
| Inventario | `inventario`, `movimiento_inventario`, `insumo` | `InventarioServlet` |
| Mesas | `mesa` | `MesaServlet` |
| Pedidos | `pedido`, `pedido_detalle` | `PedidoServlet` |
| Pagos | `pago` | `PagoServlet` |
| Reportes | consultas agregadas | `ReporteServlet` |

## Roles

Administrador, Cajero, Mesero, Jefe de Cocina, Encargado de Almacén, Gerente.

## Arquitectura MVC

```
Vista (JSP)  →  Controller (Servlet)  →  DAO (JDBC)  →  MySQL
                    ↓
              Model (entidades Java)
```

### Paquetes (`src/java/`)

| Paquete | Contenido |
|---------|-----------|
| `config` | `DatabaseConfig`, `AuthFilter`, `AppContextListener` |
| `model` | `Usuario`, `Rol`, `Categoria`, `Producto`, `Pedido`, `DetallePedido`, `Pago`, `Mesa`, `Insumo`, `Proveedor`, `MovimientoInventario` |
| `dao` | CRUD: `listar`, `registrar`, `editar`, `eliminar`, `buscarPorId` |
| `controller` | Servlets MVC |
| `utils` | `Conexion`, `Constantes` |

## Instalación

### 1. Base de datos

Ejecuta **todo** el archivo `sql/restaurante.sql` en MySQL Workbench.

El script hace `DROP DATABASE IF EXISTS restaurante` y recrea el esquema actual (sin tablas antiguas `cliente` ni `plato`).

### 2. Conexión

Edita `src/java/config/DatabaseConfig.java` (usuario y contraseña MySQL).

### 3. Librerías (`web/WEB-INF/lib/`)

- `mysql-connector-j-8.3.0.jar`
- `jakarta.servlet.jsp.jstl-api-3.0.0.jar`
- `jakarta.servlet.jsp.jstl-3.0.1.jar`

### 4. NetBeans

1. Tomcat 10 iniciado.
2. **Clean and Build**.
3. **Run** → `http://localhost:8080/Restaurante/`

## Usuarios de prueba

| Usuario | Contraseña | Rol |
|---------|------------|-----|
| admin | admin123 | Administrador |
| cajero1 | cajero123 | Cajero |
| mesero1 | mesero123 | Mesero |
| cocina1 | cocina123 | Jefe de Cocina |
| almacen1 | almacen123 | Encargado de Almacén |
| gerente1 | gerente123 | Gerente |

## URLs

| Acción | URL |
|--------|-----|
| Login | `/login.jsp` → POST `/LoginServlet` |
| Panel | `/dashboard.jsp` |
| Usuarios | `/UsuarioServlet?accion=listar` |
| Categorías | `/CategoriaServlet?accion=listar` |
| Productos | `/ProductoServlet?accion=listar` |
| Pedidos | `/PedidoServlet?accion=listar` |
