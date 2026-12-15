DROP DATABASE IF EXISTS bandischool;
CREATE DATABASE bandischool;
USE bandischool;

CREATE TABLE tipo_clase (
    id_tipo INT PRIMARY KEY,
    nombre  VARCHAR(30) NOT NULL
);


CREATE TABLE alumno (
    rut      VARCHAR(12) PRIMARY KEY,
    nombre   VARCHAR(50) NOT NULL,
    telefono VARCHAR(15) NOT NULL
);

CREATE TABLE clase (
    codigo              VARCHAR(8) PRIMARY KEY,
    fecha               varchar(10) NOT NULL,
    duracion            INT NOT NULL,
    id_tipo             INT NOT NULL,
    estado         	varchar(15) NOT NULL,
    rut_alumno          VARCHAR(12) NOT NULL,
    tipo_guitarra       VARCHAR(20),
    modalidad           BOOLEAN,
    nivel               VARCHAR(20),
    sala_practica       BOOLEAN,
    
    FOREIGN KEY (id_tipo) REFERENCES tipo_clase (id_tipo),
    FOREIGN KEY (rut_alumno) REFERENCES alumno (rut)
);

INSERT INTO tipo_clase (id_tipo, nombre) VALUES
    (1, 'Guitarra'),
    (2, 'Acordeon');
