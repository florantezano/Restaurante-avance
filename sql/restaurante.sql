-- =============================================================================
-- Sistema web: gestión de pedidos, ventas e inventario para restaurantes
-- MySQL 8+ | Ejecutar completo en Workbench o: mysql -u root -p < restaurante.sql
-- =============================================================================

DROP DATABASE IF EXISTS restaurante;

CREATE DATABASE restaurante
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE restaurante;

-- -----------------------------------------------------------------------------
-- ROLES Y USUARIOS
-- -----------------------------------------------------------------------------
CREATE TABLE rol (
  id_rol       INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(50) NOT NULL UNIQUE,
  descripcion  VARCHAR(150)
) ENGINE=InnoDB;

CREATE TABLE usuario (
  id_usuario     INT AUTO_INCREMENT PRIMARY KEY,
  nombres        VARCHAR(100) NOT NULL,
  apellidos      VARCHAR(100) NOT NULL,
  usuario_login  VARCHAR(50) NOT NULL UNIQUE,
  password       VARCHAR(100) NOT NULL,
  email          VARCHAR(150),
  id_rol         INT NOT NULL,
  activo         TINYINT(1) NOT NULL DEFAULT 1,
  fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_usuario_rol FOREIGN KEY (id_rol) REFERENCES rol (id_rol)
) ENGINE=InnoDB;

-- -----------------------------------------------------------------------------
-- CATEGORÍAS Y PRODUCTOS (menú)
-- -----------------------------------------------------------------------------
CREATE TABLE categoria (
  id_categoria INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(80) NOT NULL,
  descripcion  VARCHAR(200),
  activo       TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE producto (
  id_producto  INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(100) NOT NULL,
  descripcion  VARCHAR(255),
  precio       DECIMAL(10,2) NOT NULL,
  id_categoria INT NOT NULL,
  activo       TINYINT(1) NOT NULL DEFAULT 1,
  CONSTRAINT fk_producto_categoria
    FOREIGN KEY (id_categoria) REFERENCES categoria (id_categoria)
) ENGINE=InnoDB;

-- Stock de productos del menú
CREATE TABLE inventario (
  id_inventario        INT AUTO_INCREMENT PRIMARY KEY,
  id_producto          INT NOT NULL,
  stock_actual         INT NOT NULL DEFAULT 0,
  stock_minimo         INT NOT NULL DEFAULT 5,
  ultima_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT uk_inventario_producto UNIQUE (id_producto),
  CONSTRAINT fk_inventario_producto
    FOREIGN KEY (id_producto) REFERENCES producto (id_producto)
) ENGINE=InnoDB;

-- -----------------------------------------------------------------------------
-- PROVEEDORES E INSUMOS (almacén)
-- -----------------------------------------------------------------------------
CREATE TABLE proveedor (
  id_proveedor INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(100) NOT NULL,
  ruc          VARCHAR(20),
  telefono     VARCHAR(20),
  email        VARCHAR(150),
  direccion    VARCHAR(200),
  activo       TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE insumo (
  id_insumo            INT AUTO_INCREMENT PRIMARY KEY,
  nombre               VARCHAR(100) NOT NULL,
  descripcion          VARCHAR(255),
  unidad_medida        VARCHAR(20) NOT NULL DEFAULT 'und',
  stock_actual         INT NOT NULL DEFAULT 0,
  stock_minimo         INT NOT NULL DEFAULT 5,
  id_proveedor         INT,
  activo               TINYINT(1) NOT NULL DEFAULT 1,
  ultima_actualizacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_insumo_proveedor
    FOREIGN KEY (id_proveedor) REFERENCES proveedor (id_proveedor)
) ENGINE=InnoDB;

CREATE TABLE movimiento_inventario (
  id_movimiento    INT AUTO_INCREMENT PRIMARY KEY,
  id_producto      INT,
  id_insumo        INT,
  tipo             ENUM('ENTRADA','SALIDA','AJUSTE') NOT NULL,
  cantidad         INT NOT NULL,
  motivo           VARCHAR(200),
  id_usuario       INT,
  fecha_movimiento DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_mov_producto FOREIGN KEY (id_producto) REFERENCES producto (id_producto),
  CONSTRAINT fk_mov_insumo   FOREIGN KEY (id_insumo) REFERENCES insumo (id_insumo),
  CONSTRAINT fk_mov_usuario  FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
) ENGINE=InnoDB;

-- -----------------------------------------------------------------------------
-- MESAS
-- -----------------------------------------------------------------------------
CREATE TABLE mesa (
  id_mesa    INT AUTO_INCREMENT PRIMARY KEY,
  numero     INT NOT NULL,
  capacidad  INT NOT NULL DEFAULT 4,
  estado     ENUM('LIBRE','OCUPADA','RESERVADA','MANTENIMIENTO') NOT NULL DEFAULT 'LIBRE',
  ubicacion  VARCHAR(50),
  CONSTRAINT uk_mesa_numero UNIQUE (numero)
) ENGINE=InnoDB;

-- -----------------------------------------------------------------------------
-- PEDIDOS Y DETALLE
-- -----------------------------------------------------------------------------
CREATE TABLE pedido (
  id_pedido      INT AUTO_INCREMENT PRIMARY KEY,
  id_mesa        INT,
  id_usuario     INT NOT NULL,
  fecha_pedido   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  estado         ENUM('PENDIENTE','EN_COCINA','LISTO','ENTREGADO','PAGADO','CANCELADO')
                 NOT NULL DEFAULT 'PENDIENTE',
  total          DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  observaciones  VARCHAR(255),
  CONSTRAINT fk_pedido_mesa    FOREIGN KEY (id_mesa) REFERENCES mesa (id_mesa),
  CONSTRAINT fk_pedido_usuario FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
) ENGINE=InnoDB;

CREATE TABLE pedido_detalle (
  id_detalle       INT AUTO_INCREMENT PRIMARY KEY,
  id_pedido        INT NOT NULL,
  id_producto      INT NOT NULL,
  cantidad         INT NOT NULL DEFAULT 1,
  precio_unitario  DECIMAL(10,2) NOT NULL,
  subtotal         DECIMAL(10,2) NOT NULL,
  estado_item      ENUM('PENDIENTE','EN_COCINA','LISTO') NOT NULL DEFAULT 'PENDIENTE',
  CONSTRAINT fk_detalle_pedido   FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido) ON DELETE CASCADE,
  CONSTRAINT fk_detalle_producto FOREIGN KEY (id_producto) REFERENCES producto (id_producto)
) ENGINE=InnoDB;

-- -----------------------------------------------------------------------------
-- PAGOS
-- -----------------------------------------------------------------------------
CREATE TABLE pago (
  id_pago      INT AUTO_INCREMENT PRIMARY KEY,
  id_pedido    INT NOT NULL,
  monto        DECIMAL(10,2) NOT NULL,
  metodo_pago  ENUM('EFECTIVO','TARJETA','TRANSFERENCIA','YAPE') NOT NULL,
  fecha_pago   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  id_usuario   INT NOT NULL,
  referencia   VARCHAR(50),
  CONSTRAINT fk_pago_pedido  FOREIGN KEY (id_pedido) REFERENCES pedido (id_pedido),
  CONSTRAINT fk_pago_usuario FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
) ENGINE=InnoDB;

-- =============================================================================
-- DATOS INICIALES
-- =============================================================================

INSERT INTO rol (nombre, descripcion) VALUES
('Administrador',        'Control total del sistema'),
('Cajero',               'Registro de pagos y cierre de ventas'),
('Mesero',               'Toma de pedidos en mesas'),
('Jefe de Cocina',       'Gestión de preparación de pedidos'),
('Encargado de Almacén', 'Control de inventario y stock'),
('Gerente',              'Reportes y supervisión general');

INSERT INTO usuario (nombres, apellidos, usuario_login, password, email, id_rol) VALUES
('Admin',   'Sistema', 'admin',    'admin123',   'admin@restaurante.com',    1),
('Carlos',  'Ruiz',    'cajero1',  'cajero123',  'cajero@restaurante.com',   2),
('María',   'López',   'mesero1',  'mesero123',  'mesero@restaurante.com',   3),
('Pedro',   'Vega',    'cocina1',  'cocina123',  'cocina@restaurante.com',   4),
('Laura',   'Díaz',    'almacen1', 'almacen123', 'almacen@restaurante.com',  5),
('Roberto', 'Mendoza', 'gerente1', 'gerente123', 'gerente@restaurante.com',  6);

INSERT INTO categoria (nombre, descripcion) VALUES
('Entradas',       'Aperitivos y entradas'),
('Platos fuertes', 'Platos principales'),
('Bebidas',        'Bebidas frías y calientes'),
('Postres',        'Postres y dulces');

INSERT INTO producto (nombre, descripcion, precio, id_categoria) VALUES
('Ensalada César', 'Lechuga, pollo, crutones',  8.50, 1),
('Lomo saltado',   'Carne, papas, arroz',      15.00, 2),
('Limonada',       'Natural 500ml',             3.00, 3),
('Cheesecake',     'Porción individual',        6.50, 4);

INSERT INTO inventario (id_producto, stock_actual, stock_minimo) VALUES
(1, 50, 10),
(2, 30,  8),
(3, 100, 20),
(4, 25,  5);

INSERT INTO proveedor (nombre, ruc, telefono, email, direccion) VALUES
('Distribuidora Lima SAC', '20123456789', '01-555-0100', 'ventas@lima.com', 'Av. Industrial 120'),
('Frutas del Norte',       '20987654321', '01-555-0200', 'pedidos@frutas.com', 'Mercado 45');

INSERT INTO insumo (nombre, descripcion, unidad_medida, stock_actual, stock_minimo, id_proveedor) VALUES
('Pollo',        'Pechuga fresca',     'kg',  20,  5, 1),
('Papa',         'Papa amarilla',      'kg',  50, 10, 1),
('Limón',        'Limón ácido',        'kg',  30,  8, 2),
('Aceite',       'Aceite vegetal',     'L',   15,  3, 1);

INSERT INTO mesa (numero, capacidad, estado, ubicacion) VALUES
(1, 4, 'LIBRE', 'Salón principal'),
(2, 4, 'LIBRE', 'Salón principal'),
(3, 6, 'LIBRE', 'Terraza'),
(4, 2, 'LIBRE', 'Barra');

INSERT INTO pedido (id_mesa, id_usuario, estado, total, observaciones) VALUES
(1, 3, 'PAGADO', 23.50, 'Sin cebolla');

INSERT INTO pedido_detalle (id_pedido, id_producto, cantidad, precio_unitario, subtotal) VALUES
(1, 1, 1,  8.50,  8.50),
(1, 2, 1, 15.00, 15.00);

INSERT INTO pago (id_pedido, monto, metodo_pago, id_usuario, referencia) VALUES
(1, 23.50, 'EFECTIVO', 2, 'PAG-001');
