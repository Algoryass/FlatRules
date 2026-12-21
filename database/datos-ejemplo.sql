-- =====================================================================
-- FlatRules · Datos de ejemplo para probar la app
-- (las contraseñas son de prueba; en la app real se guardarán cifradas)
-- =====================================================================
USE flatrules;
SET NAMES utf8mb4;

INSERT INTO piso (nombre, direccion, codigo_invitacion, fecha_creacion) VALUES
  ('Piso Gran Vía', 'Calle Gran Vía 12, 3ºB, Madrid', 'GV2026', '2026-09-01');

INSERT INTO usuario (id_piso, nombre, email, password_hash, rol, fecha_registro) VALUES
  (1, 'Ilyass', 'ilyass@flatrules.test', 'pendiente-de-cifrar', 'admin',   '2026-09-01'),
  (1, 'Yahia',  'yahia@flatrules.test',  'pendiente-de-cifrar', 'miembro', '2026-09-02'),
  (1, 'Ángels', 'angels@flatrules.test', 'pendiente-de-cifrar', 'miembro', '2026-09-02');

INSERT INTO norma (id_piso, titulo, descripcion, estado) VALUES
  (1, 'No ruido después de las 23:00', 'Entre semana, silencio a partir de las 23:00.', 'aceptada'),
  (1, 'Fregar los platos el mismo día', NULL, 'propuesta');

INSERT INTO tarea (id_piso, id_usuario, titulo, fecha_limite, hecha) VALUES
  (1, 1, 'Sacar la basura',    '2026-12-22', FALSE),
  (1, 2, 'Limpiar el baño',    '2026-12-23', FALSE),
  (1, 3, 'Comprar papel',      '2026-12-20', TRUE);

INSERT INTO gasto (id_piso, id_usuario, concepto, importe, fecha) VALUES
  (1, 2, 'Factura de la luz', 60.00, '2026-12-05'),
  (1, 1, 'Internet',          35.90, '2026-12-01');

INSERT INTO votacion (id_piso, pregunta, fecha_cierre) VALUES
  (1, '¿Compramos un router nuevo?', '2026-12-31');

INSERT INTO voto (id_votacion, id_usuario, respuesta) VALUES
  (1, 2, TRUE),
  (1, 3, FALSE);
