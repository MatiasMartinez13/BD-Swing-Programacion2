-- Ejecutar este archivo si quiero preparar todas las bases del proyecto.
-- Luego cambia la contrasena en las clases ConexionDB o en EmpleadosAvanzadoVista.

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

DROP DATABASE IF EXISTS empresa_db_avanzado;
CREATE DATABASE empresa_db_avanzado CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE empresa_db_avanzado;

CREATE TABLE departamentos (
    id_depto INT AUTO_INCREMENT PRIMARY KEY,
    nombre_depto VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    id_depto INT NOT NULL,
    foto VARCHAR(255),
    CONSTRAINT fk_empleados_departamentos
        FOREIGN KEY (id_depto)
        REFERENCES departamentos(id_depto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

INSERT INTO departamentos (nombre_depto) VALUES
('Recursos Humanos'),
('Sistemas'),
('Finanzas'),
('Ventas'),
('Administracion'),
('Soporte');

INSERT INTO empleados (nombre, id_depto, foto) VALUES
('Ana Garcia', 1, NULL),
('Luis Perez', 2, NULL),
('Marina Lopez', 3, NULL),
('Carlos Ruiz', 4, NULL);
