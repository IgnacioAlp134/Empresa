Create database empresa;

USE empresa;

create table empleados(
id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    departamento VARCHAR(100) NOT NULL
);

INSERT INTO empleados (nombre, departamento) VALUES 
('David Mora', 'Ventas'),
('Maria Fernandez', 'Recursos Humanos'),
('Carlos Perez', 'IT'),
('Ana Hernandez', 'Contabilidad');

select * from empleados;

