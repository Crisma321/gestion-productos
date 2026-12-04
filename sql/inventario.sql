CREATE DATABASE IF NOT EXISTS inventario CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE inventario;

CREATE TABLE IF NOT EXISTS producto (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nombre   VARCHAR(100)  NOT NULL,
    precio   DECIMAL(12,2) NOT NULL CHECK (precio >= 0),
    cantidad INT           NOT NULL CHECK (cantidad >= 0)
);

INSERT INTO producto (nombre, precio, cantidad) VALUES
    ('Producto de ejemplo 1', 15000.00, 10),
    ('Producto de ejemplo 2', 32500.50, 4);
