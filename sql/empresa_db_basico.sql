-- Base para los ejercicios que usan empresa_db con departamento como texto.

DROP DATABASE IF EXISTS empresa_db;
CREATE DATABASE empresa_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE empresa_db;

CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    departamento VARCHAR(50) NOT NULL
);

INSERT INTO empleados (nombre, departamento) VALUES
('Ana Garcia', 'Recursos Humanos'),
('Luis Perez', 'Sistemas'),
('Marina Lopez', 'Finanzas'),
('Carlos Ruiz', 'Ventas'),
('Sofia Romero', 'Administracion'),
('Diego Molina', 'Sistemas');
