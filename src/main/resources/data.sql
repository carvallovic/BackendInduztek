INSERT INTO tabla_usuarios (id, nombre_usuario, correo, contrasena, perfil)
SELECT 1, 'Administrador Induztek', 'admin@induztek.cl', '123456', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM tabla_usuarios WHERE id = 1 OR correo = 'admin@induztek.cl');

INSERT INTO tabla_usuarios (id, nombre_usuario, correo, contrasena, perfil)
SELECT 2, 'Administrador Duoc', 'admin@duocuc.cl', '123456', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM tabla_usuarios WHERE id = 2 OR correo = 'admin@duocuc.cl');

INSERT INTO tabla_usuarios (id, nombre_usuario, correo, contrasena, perfil)
SELECT 3, 'Técnico Induztek', 'tecnico@induztek.cl', '123456', 'TECNICO'
WHERE NOT EXISTS (SELECT 1 FROM tabla_usuarios WHERE id = 3 OR correo = 'tecnico@induztek.cl');

INSERT INTO tabla_usuarios (id, nombre_usuario, correo, contrasena, perfil)
SELECT 4, 'Técnico Duoc', 'tec@duocuc.cl', '123456', 'TECNICO'
WHERE NOT EXISTS (SELECT 1 FROM tabla_usuarios WHERE id = 4 OR correo = 'tec@duocuc.cl');

INSERT INTO tabla_usuarios (id, nombre_usuario, correo, contrasena, perfil)
SELECT 5, 'Cliente Induztek', 'cliente@induztek.cl', '123456', 'CLIENTE'
WHERE NOT EXISTS (SELECT 1 FROM tabla_usuarios WHERE id = 5 OR correo = 'cliente@induztek.cl');

INSERT INTO tabla_usuarios (id, nombre_usuario, correo, contrasena, perfil)
SELECT 6, 'Cliente Duoc', 'cliente@duocuc.cl', '123456', 'CLIENTE'
WHERE NOT EXISTS (SELECT 1 FROM tabla_usuarios WHERE id = 6 OR correo = 'cliente@duocuc.cl');

INSERT INTO tabla_equipos
    (id, nombre_equipo, codigo_equipo, ubicacion_equipo, estado_equipo, cliente_id, cliente_nombre)
SELECT 1, 'Transformador Principal', 'TR-501', 'Providencia, Región Metropolitana',
       'Operativo', 5, 'Cliente Induztek'
WHERE NOT EXISTS (SELECT 1 FROM tabla_equipos WHERE id = 1);

INSERT INTO tabla_equipos
    (id, nombre_equipo, codigo_equipo, ubicacion_equipo, estado_equipo, cliente_id, cliente_nombre)
SELECT 2, 'Generador de Repuesto', 'GEN-502', 'Huechuraba, Región Metropolitana',
       'Operativo', 5, 'Cliente Induztek'
WHERE NOT EXISTS (SELECT 1 FROM tabla_equipos WHERE id = 2);

INSERT INTO tabla_equipos
    (id, nombre_equipo, codigo_equipo, ubicacion_equipo, estado_equipo, cliente_id, cliente_nombre)
SELECT 3, 'Tablero Eléctrico General', 'TG-601', 'Edificio Central',
       'Operativo', 6, 'Cliente Duoc'
WHERE NOT EXISTS (SELECT 1 FROM tabla_equipos WHERE id = 3);

INSERT INTO tabla_mediciones
    (id, equipo_id, valor_medido, unidad_medida, fecha_registro, observaciones, foto_uri, usuario_id, tecnico_nombre)
SELECT 1, 1, 650.0, 'Watts', '10/11/2026 10:15 hrs.',
       'Medición inicial de potencia de arranque', '', 4, 'Técnico Duoc'
WHERE NOT EXISTS (SELECT 1 FROM tabla_mediciones WHERE id = 1);

INSERT INTO tabla_mediciones
    (id, equipo_id, valor_medido, unidad_medida, fecha_registro, observaciones, foto_uri, usuario_id, tecnico_nombre)
SELECT 2, 1, 666.0, 'Watts', '17/11/2026 14:35 hrs.',
       'Inspección rutinaria todo OK', '', 4, 'Técnico Duoc'
WHERE NOT EXISTS (SELECT 1 FROM tabla_mediciones WHERE id = 2);
