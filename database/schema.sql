-- =====================================================================
-- FlatRules · Base de datos (versión 1)
-- Grupo 2 · IES El Lago · MySQL 8
-- 7 tablas · 9 relaciones 1:N (ver docs/mapa-base-de-datos.png)
-- Docker ejecuta este archivo solo la primera vez que crea la BBDD.
-- =====================================================================

SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS flatrules
  CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE flatrules;

-- ---------------------------------------------------------------------
-- piso: el piso compartido. Todo lo demás depende de él.
-- ---------------------------------------------------------------------
CREATE TABLE piso (
  id_piso           INT          NOT NULL AUTO_INCREMENT,
  nombre            VARCHAR(80)  NOT NULL,
  direccion         VARCHAR(150) NULL,
  codigo_invitacion VARCHAR(10)  NOT NULL,
  fecha_creacion    DATE         NOT NULL,
  PRIMARY KEY (id_piso),
  UNIQUE (codigo_invitacion)                     -- RN2
);

-- ---------------------------------------------------------------------
-- usuario: cada persona con cuenta. Vive en un solo piso (RN1).
-- ---------------------------------------------------------------------
CREATE TABLE usuario (
  id_usuario     INT          NOT NULL AUTO_INCREMENT,
  id_piso        INT          NOT NULL,
  nombre         VARCHAR(80)  NOT NULL,
  email          VARCHAR(120) NOT NULL,
  password_hash  VARCHAR(255) NOT NULL,            -- RN7: siempre cifrada
  rol            VARCHAR(10)  NOT NULL,            -- admin | miembro
  fecha_registro DATE         NOT NULL,
  PRIMARY KEY (id_usuario),
  UNIQUE (email),                                  -- RN2
  FOREIGN KEY (id_piso) REFERENCES piso (id_piso)
);

-- ---------------------------------------------------------------------
-- norma: regla de convivencia de un piso.
-- ---------------------------------------------------------------------
CREATE TABLE norma (
  id_norma    INT          NOT NULL AUTO_INCREMENT,
  id_piso     INT          NOT NULL,
  titulo      VARCHAR(100) NOT NULL,
  descripcion TEXT         NULL,
  estado      VARCHAR(15)  NOT NULL,               -- propuesta | aceptada
  PRIMARY KEY (id_norma),
  FOREIGN KEY (id_piso) REFERENCES piso (id_piso)
);

-- ---------------------------------------------------------------------
-- tarea: tarea de la casa asignada a un usuario (RN4).
-- ---------------------------------------------------------------------
CREATE TABLE tarea (
  id_tarea     INT          NOT NULL AUTO_INCREMENT,
  id_piso      INT          NOT NULL,
  id_usuario   INT          NOT NULL,
  titulo       VARCHAR(100) NOT NULL,
  fecha_limite DATE         NULL,
  hecha        BOOLEAN      NOT NULL DEFAULT FALSE,
  PRIMARY KEY (id_tarea),
  FOREIGN KEY (id_piso)    REFERENCES piso (id_piso),
  FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
);

-- ---------------------------------------------------------------------
-- gasto: pago hecho por un usuario para el piso (RN5).
-- El reparto NO se guarda: se calcula importe / personas del piso.
-- ---------------------------------------------------------------------
CREATE TABLE gasto (
  id_gasto   INT           NOT NULL AUTO_INCREMENT,
  id_piso    INT           NOT NULL,
  id_usuario INT           NOT NULL,
  concepto   VARCHAR(120)  NOT NULL,
  importe    DECIMAL(10,2) NOT NULL,
  fecha      DATE          NOT NULL,
  PRIMARY KEY (id_gasto),
  FOREIGN KEY (id_piso)    REFERENCES piso (id_piso),
  FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
);

-- ---------------------------------------------------------------------
-- votacion: pregunta para decidir en grupo.
-- ---------------------------------------------------------------------
CREATE TABLE votacion (
  id_votacion  INT          NOT NULL AUTO_INCREMENT,
  id_piso      INT          NOT NULL,
  pregunta     VARCHAR(200) NOT NULL,
  fecha_cierre DATE         NULL,
  PRIMARY KEY (id_votacion),
  FOREIGN KEY (id_piso) REFERENCES piso (id_piso)
);

-- ---------------------------------------------------------------------
-- voto: el sí/no de un usuario en una votación.
-- ---------------------------------------------------------------------
CREATE TABLE voto (
  id_voto     INT     NOT NULL AUTO_INCREMENT,
  id_votacion INT     NOT NULL,
  id_usuario  INT     NOT NULL,
  respuesta   BOOLEAN NOT NULL,                    -- 1 = sí, 0 = no
  PRIMARY KEY (id_voto),
  UNIQUE (id_votacion, id_usuario),                -- RN6: un voto por persona
  FOREIGN KEY (id_votacion) REFERENCES votacion (id_votacion),
  FOREIGN KEY (id_usuario)  REFERENCES usuario (id_usuario)
);
