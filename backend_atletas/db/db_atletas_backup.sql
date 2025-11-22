-- Backup / script de creación para el proyecto de atletas
-- Base de datos: db_atletas

-- 1) Crear base de datos
CREATE DATABASE IF NOT EXISTS db_atletas
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE db_atletas;

-- 2) Tabla de atletas
CREATE TABLE IF NOT EXISTS athlete (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre        VARCHAR(100) NOT NULL,
  edad          INT          NOT NULL,
  disciplina    VARCHAR(100) NOT NULL,
  departamento  VARCHAR(100) NOT NULL,
  nacionalidad  VARCHAR(100) NOT NULL,
  fecha_ingreso DATE         NOT NULL
);

-- 3) Tabla de entrenamientos
CREATE TABLE IF NOT EXISTS training (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  fecha      DATE         NOT NULL,
  tipo       VARCHAR(50)  NOT NULL,
  valor      DOUBLE       NOT NULL,
  ubicacion  VARCHAR(20)  NOT NULL,  -- 'nacional' / 'internacional'
  pais       VARCHAR(100) NULL,
  athlete_id BIGINT       NOT NULL,
  CONSTRAINT fk_training_athlete
    FOREIGN KEY (athlete_id) REFERENCES athlete(id)
);

-- 4) Tabla de usuarios de la app (para login)
CREATE TABLE IF NOT EXISTS app_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50)  NOT NULL UNIQUE,
  password VARCHAR(200) NOT NULL,
  role     VARCHAR(20)  NOT NULL
);

-- 5) Datos de ejemplo (puedes borrarlos o cambiarlos)
INSERT INTO athlete (nombre, edad, disciplina, departamento, nacionalidad, fecha_ingreso) VALUES
('Ana Gomez',      22, 'Atletismo', 'Guatemala',      'Guatemala', '2023-01-10'),
('Luis Martinez',  25, 'Natacion',  'Sacatepequez',   'Guatemala', '2022-07-05'),
('Mariana Silva',  21, 'Pesas',     'Quetzaltenango', 'Guatemala', '2024-03-15');

INSERT INTO training (fecha, tipo, valor, ubicacion, pais, athlete_id) VALUES
('2024-08-01', 'resistencia', 12.5, 'nacional',      NULL,      1),
('2024-08-15', 'fuerza',      180.0, 'nacional',     NULL,      3),
('2024-09-03', 'tecnica',     9.7,  'internacional', 'Mexico',  2),
('2024-10-11', 'resistencia', 11.8, 'internacional', 'USA',     1),
('2024-11-01', 'fuerza',      185.0, 'nacional',     NULL,      3),
('2024-11-02', 'tecnica',     9.5,  'nacional',      NULL,      2);

-- Usuario por defecto para login (coincide con tu SecurityConfig)
INSERT INTO app_user (username, password, role) VALUES
('admin', '{noop}admin', 'ADMIN');
