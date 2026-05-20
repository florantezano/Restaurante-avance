-- Script base de datos - Sistema Restaurante
-- Ejecutar en MySQL Workbench o: mysql -u root -p < restaurante.sql

CREATE DATABASE IF NOT EXISTS restaurante
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE restaurante;

CREATE TABLE cliente (
  id_cliente   INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(100) NOT NULL,
  apellido     VARCHAR(100) NOT NULL,
  email        VARCHAR(150),
  telefono     VARCHAR(20),
  direccion    VARCHAR(200)
);

CREATE TABLE plato (
  id_plato     INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(100) NOT NULL,
  descripcion  VARCHAR(255),
  precio       DECIMAL(10,2) NOT NULL,
  categoria    VARCHAR(50),
  disponible   TINYINT(1) DEFAULT 1
);

CREATE TABLE pedido (
  id_pedido    INT AUTO_INCREMENT PRIMARY KEY,
  id_cliente   INT NOT NULL,
  fecha_pedido DATETIME DEFAULT CURRENT_TIMESTAMP,
  total        DECIMAL(10,2) NOT NULL DEFAULT 0,
  estado       VARCHAR(20) DEFAULT 'PENDIENTE',
  CONSTRAINT fk_pedido_cliente
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
      ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE pedido_detalle (
  id_detalle       INT AUTO_INCREMENT PRIMARY KEY,
  id_pedido        INT NOT NULL,
  id_plato         INT NOT NULL,
  cantidad         INT NOT NULL DEFAULT 1,
  precio_unitario  DECIMAL(10,2) NOT NULL,
  CONSTRAINT fk_detalle_pedido
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido)
      ON DELETE CASCADE,
  CONSTRAINT fk_detalle_plato
    FOREIGN KEY (id_plato) REFERENCES plato(id_plato)
      ON DELETE RESTRICT
);

INSERT INTO cliente (nombre, apellido, email, telefono, direccion) VALUES
('Ana', 'García', 'ana@mail.com', '555-1001', 'Calle 1'),
('Luis', 'Pérez', 'luis@mail.com', '555-1002', 'Calle 2');

INSERT INTO plato (nombre, descripcion, precio, categoria, disponible) VALUES
('Ensalada César', 'Lechuga, pollo, crutones', 8.50, 'Entrada', 1),
('Lomo saltado', 'Carne, papas, arroz', 15.00, 'Plato fuerte', 1),
('Limonada', 'Natural 500ml', 3.00, 'Bebida', 1);
