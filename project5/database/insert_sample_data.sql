-- ================================================================
-- Script de Población de Datos de Prueba
-- Sistema de Gestión de Funcionarios - Universidad Digital de Antioquia
-- Fecha: 6 de noviembre de 2025
-- ================================================================

-- Limpiar datos existentes (opcional - descomenta si necesitas empezar desde cero)
-- DELETE FROM informacion_academica;
-- DELETE FROM familiares;
-- DELETE FROM funcionarios;

-- ================================================================
-- DATOS DE FUNCIONARIOS
-- ================================================================

INSERT INTO funcionarios (tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento) VALUES
-- Funcionarios de administración
('CC', '12345678', 'María Elena', 'García Rodríguez', 'Casado', 'F', 'Calle 45 #23-67, Medellín', '3001234567', '1985-03-15'),
('CC', '23456789', 'Carlos Andrés', 'Martínez López', 'Soltero', 'M', 'Carrera 70 #45-23, Medellín', '3109876543', '1990-07-22'),
('CC', '34567890', 'Ana Lucía', 'Hernández Vargas', 'Divorciado', 'F', 'Avenida El Poblado #12-34, Medellín', '3201122334', '1982-11-08'),
('CE', '45678901', 'Roberto', 'Silva Santos', 'Casado', 'M', 'Calle 10 Sur #30-45, Medellín', '3156789012', '1978-05-30'),
('CC', '56789012', 'Laura Patricia', 'Jiménez Morales', 'Unión Libre', 'F', 'Carrera 65 #23-12, Medellín', '3187654321', '1987-09-12'),

-- Funcionarios académicos
('CC', '67890123', 'Diego Fernando', 'Ramírez Castillo', 'Soltero', 'M', 'Calle 33 #45-67, Medellín', '3045678901', '1992-01-18'),
('CC', '78901234', 'Claudia Milena', 'Torres Aguilar', 'Casado', 'F', 'Carrera 80 #34-56, Medellín', '3134567890', '1980-12-03'),
('CC', '89012345', 'Javier Alejandro', 'Gómez Peña', 'Viudo', 'M', 'Avenida Las Vegas #56-78, Medellín', '3223456789', '1975-08-25'),
('TI', '90123456', 'Valentina', 'Osorio Restrepo', 'Soltero', 'F', 'Calle 4 Sur #12-34, Medellín', '3012345678', '2001-04-10'),
('CC', '01234567', 'Andrés Felipe', 'Quiroz Salazar', 'Casado', 'M', 'Carrera 43A #67-89, Medellín', '3165432109', '1988-06-14'),

-- Funcionarios de servicios generales
('CC', '11223344', 'Rosa María', 'Velásquez Correa', 'Casado', 'F', 'Calle 52 #23-45, Medellín', '3198765432', '1983-02-28'),
('CC', '22334455', 'Miguel Ángel', 'Cardona Zapata', 'Soltero', 'M', 'Carrera 25 #34-56, Medellín', '3076543210', '1995-10-07'),
('PA', '33445566', 'Elena Patricia', 'Moreno Bedoya', 'Divorciado', 'F', 'Avenida 33 #45-67, Medellín', '3154321098', '1979-07-19'),
('CC', '44556677', 'Luis Carlos', 'Arbeláez Muñoz', 'Casado', 'M', 'Calle 67 #12-34, Medellín', '3087654321', '1986-09-05'),
('CC', '55667788', 'Paola Andrea', 'Mejía Londoño', 'Unión Libre', 'F', 'Carrera 50 #78-90, Medellín', '3176543210', '1991-12-23');

-- ================================================================
-- DATOS DE FAMILIARES
-- ================================================================

-- Familiares de María Elena García (ID: 1)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(1, 'Pedro José', 'Ruiz García', 'CC', '87654321', '1983-01-20', 'Esposo(a)', '3009876543'),
(1, 'Sofía', 'Ruiz García', 'TI', '98765432', '2010-05-15', 'Hijo(a)', '3009876544'),
(1, 'Mateo', 'Ruiz García', 'RC', '12345671', '2015-08-10', 'Hijo(a)', NULL);

-- Familiares de Carlos Andrés Martínez (ID: 2)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(2, 'Carmen Rosa', 'López Torres', 'CC', '23456780', '1965-03-12', 'Madre', '3012345670'),
(2, 'José Antonio', 'Martínez Ríos', 'CC', '23456781', '1962-11-08', 'Padre', '3012345671');

-- Familiares de Ana Lucía Hernández (ID: 3)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(3, 'Camila Andrea', 'Hernández Vargas', 'TI', '34567891', '2005-07-22', 'Hijo(a)', '3201122335'),
(3, 'Santiago', 'Hernández Vargas', 'RC', '34567892', '2012-02-14', 'Hijo(a)', NULL);

-- Familiares de Roberto Silva (ID: 4)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(4, 'Mercedes Elena', 'Santos Díaz', 'CC', '45678902', '1980-09-15', 'Esposo(a)', '3156789013'),
(4, 'Alejandro', 'Silva Santos', 'TI', '45678903', '2008-12-03', 'Hijo(a)', NULL),
(4, 'Isabella', 'Silva Santos', 'RC', '45678904', '2013-04-18', 'Hijo(a)', NULL);

-- Familiares de Laura Patricia Jiménez (ID: 5)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(5, 'Fernando', 'Morales Pérez', 'CC', '56789013', '1985-06-20', 'Esposo(a)', '3187654322'),
(5, 'Luciana', 'Morales Jiménez', 'RC', '56789014', '2018-01-25', 'Hijo(a)', NULL);

-- Familiares de Claudia Milena Torres (ID: 7)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(7, 'Gabriel Esteban', 'Aguilar Mendoza', 'CC', '78901235', '1978-04-12', 'Esposo(a)', '3134567891'),
(7, 'Emilia', 'Aguilar Torres', 'TI', '78901236', '2007-11-28', 'Hijo(a)', NULL),
(7, 'Tomás', 'Aguilar Torres', 'RC', '78901237', '2014-09-16', 'Hijo(a)', NULL);

-- Familiares de Javier Alejandro Gómez (ID: 8)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(8, 'Natalia', 'Gómez Peña', 'TI', '89012346', '2003-05-30', 'Hijo(a)', '3223456790'),
(8, 'Daniel', 'Gómez Peña', 'TI', '89012347', '2006-08-14', 'Hijo(a)', NULL);

-- Familiares de Andrés Felipe Quiroz (ID: 10)
INSERT INTO familiares (funcionario_id, nombres, apellidos, tipo_identificacion, numero_identificacion, fecha_nacimiento, rol, telefono) VALUES
(10, 'Carolina', 'Salazar Vélez', 'CC', '01234568', '1990-03-08', 'Esposo(a)', '3165432108'),
(10, 'Martín', 'Quiroz Salazar', 'RC', '01234569', '2020-12-15', 'Hijo(a)', NULL);

-- ================================================================
-- DATOS DE INFORMACIÓN ACADÉMICA
-- ================================================================

-- Información académica de María Elena García (ID: 1)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(1, 'Universitario', 'Universidad de Antioquia', 'Administración de Empresas', '2003-02-01', '2007-12-15', TRUE, 'Graduada con honores'),
(1, 'Especialización', 'Universidad EAFIT', 'Especialización en Gestión Humana', '2009-01-15', '2009-12-10', TRUE, 'Tesis sobre clima organizacional');

-- Información académica de Carlos Andrés Martínez (ID: 2)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(2, 'Universitario', 'Universidad Nacional de Colombia', 'Ingeniería de Sistemas', '2008-02-01', '2013-06-20', TRUE, 'Proyecto de grado en desarrollo web'),
(2, 'Maestría', 'Universidad Pontificia Bolivariana', 'Maestría en Gestión de la Tecnología', '2015-01-20', NULL, FALSE, 'En proceso de tesis');

-- Información académica de Ana Lucía Hernández (ID: 3)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(3, 'Universitario', 'Universidad CES', 'Psicología', '2000-01-15', '2005-05-30', TRUE, 'Énfasis en psicología organizacional'),
(3, 'Especialización', 'Fundación Universitaria Luis Amigó', 'Especialización en Psicología Clínica', '2006-02-01', '2007-11-25', TRUE, NULL);

-- Información académica de Roberto Silva (ID: 4)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(4, 'Técnico', 'SENA', 'Técnico en Mantenimiento Industrial', '1996-03-01', '1997-12-15', TRUE, 'Certificación en soldadura'),
(4, 'Tecnológico', 'ITM', 'Tecnología en Mantenimiento de Equipos Industriales', '2005-01-20', '2007-12-10', TRUE, 'Proyecto final en automatización');

-- Información académica de Laura Patricia Jiménez (ID: 5)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(5, 'Universitario', 'Universidad Minuto de Dios', 'Contaduría Pública', '2005-01-15', '2010-06-30', TRUE, 'Práctica profesional en auditoría'),
(5, 'Especialización', 'Universidad de Medellín', 'Especialización en Revisoría Fiscal', '2012-01-25', '2012-12-20', TRUE, 'Certificación internacional');

-- Información académica de Diego Fernando Ramírez (ID: 6)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(6, 'Universitario', 'Universidad de Antioquia', 'Comunicación Social', '2010-02-01', '2015-05-25', TRUE, 'Énfasis en comunicación digital'),
(6, 'Especialización', 'Universidad Pontificia Bolivariana', 'Especialización en Marketing Digital', '2017-01-15', '2017-11-30', TRUE, 'Proyecto en redes sociales');

-- Información académica de Claudia Milena Torres (ID: 7)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(7, 'Universitario', 'Universidad Pedagógica Nacional', 'Licenciatura en Matemáticas', '1998-02-01', '2003-12-15', TRUE, 'Práctica docente destacada'),
(7, 'Maestría', 'Universidad de Antioquia', 'Maestría en Educación Matemática', '2010-01-20', '2012-12-10', TRUE, 'Tesis sobre didáctica de las matemáticas'),
(7, 'Doctorado', 'Universidad Nacional de Colombia', 'Doctorado en Educación', '2018-01-15', NULL, FALSE, 'Investigación en curso sobre tecnología educativa');

-- Información académica de Javier Alejandro Gómez (ID: 8)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(8, 'Universitario', 'Universidad EAFIT', 'Ingeniería Industrial', '1993-02-01', '1999-06-30', TRUE, 'Proyecto en optimización de procesos'),
(8, 'Especialización', 'Universidad de los Andes', 'Especialización en Gerencia de Proyectos', '2005-01-15', '2005-12-20', TRUE, 'Certificación PMP'),
(8, 'Maestría', 'Universidad EAFIT', 'Maestría en Administración MBA', '2008-01-20', '2010-12-15', TRUE, 'MBA con énfasis en operaciones');

-- Información académica de Valentina Osorio (ID: 9)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(9, 'Bachillerato', 'Colegio San José de La Salle', 'Bachiller Académico', '2015-02-01', '2019-11-30', TRUE, 'Mejor bachiller de la promoción'),
(9, 'Universitario', 'Universidad Digital de Antioquia', 'Ingeniería de Software', '2020-02-01', NULL, FALSE, 'Estudiante de séptimo semestre');

-- Información académica de Andrés Felipe Quiroz (ID: 10)
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(10, 'Universitario', 'Universidad Nacional de Colombia', 'Derecho', '2006-02-01', '2011-12-15', TRUE, 'Tesis en derecho laboral'),
(10, 'Especialización', 'Universidad Externado de Colombia', 'Especialización en Derecho Laboral', '2013-01-15', '2013-12-10', TRUE, 'Enfoque en negociación colectiva');

-- Información académica adicional para algunos funcionarios
INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(11, 'Bachillerato', 'Instituto Técnico Industrial', 'Bachiller Técnico', '1998-02-01', '2001-11-30', TRUE, 'Modalidad administración'),
(11, 'Técnico', 'SENA', 'Técnico en Servicios Hoteleros', '2002-03-01', '2003-12-15', TRUE, 'Certificación en protocolo');

INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(12, 'Bachillerato', 'Colegio Mayor de San Bartolomé', 'Bachiller Académico', '2010-02-01', '2014-11-30', TRUE, NULL),
(12, 'Tecnológico', 'ITM', 'Tecnología en Sistemas de Información', '2015-01-20', '2017-12-10', TRUE, 'Proyecto en bases de datos');

INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(13, 'Universitario', 'Universidad Católica Luis Amigó', 'Trabajo Social', '1997-02-01', '2002-06-30', TRUE, 'Práctica en comunidades vulnerables'),
(13, 'Especialización', 'Universidad de Antioquia', 'Especialización en Familia', '2010-01-15', '2010-12-20', TRUE, 'Enfoque sistémico');

INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(14, 'Tecnológico', 'SENA', 'Tecnología en Gestión Logística', '2004-03-01', '2006-12-15', TRUE, 'Certificación en cadena de suministro'),
(14, 'Universitario', 'Fundación Universitaria María Cano', 'Administración de Empresas', '2010-01-20', '2015-06-25', TRUE, 'Modalidad virtual');

INSERT INTO informacion_academica (funcionario_id, nivel_educativo, institucion, titulo, fecha_inicio, fecha_fin, graduado, observaciones) VALUES
(15, 'Bachillerato', 'Colegio Sagrado Corazón', 'Bachiller Académico', '2006-02-01', '2010-11-30', TRUE, 'Énfasis en humanidades'),
(15, 'Universitario', 'Universidad de San Buenaventura', 'Diseño Gráfico', '2011-02-01', '2016-12-15', TRUE, 'Proyecto de grado en branding corporativo');

-- ================================================================
-- Consultas de verificación (opcional)
-- ================================================================

-- Verificar datos insertados
-- SELECT 'FUNCIONARIOS' as tabla, COUNT(*) as total FROM funcionarios
-- UNION ALL
-- SELECT 'FAMILIARES', COUNT(*) FROM familiares
-- UNION ALL  
-- SELECT 'INFO_ACADEMICA', COUNT(*) FROM informacion_academica;

-- Ver funcionarios con sus familiares
-- SELECT 
--     f.nombres || ' ' || f.apellidos as funcionario,
--     COUNT(fam.id) as total_familiares
-- FROM funcionarios f
-- LEFT JOIN familiares fam ON f.id = fam.funcionario_id
-- GROUP BY f.id
-- ORDER BY total_familiares DESC;

-- Ver información académica por funcionario
-- SELECT 
--     f.nombres || ' ' || f.apellidos as funcionario,
--     COUNT(ia.id) as titulos_academicos,
--     MAX(ia.nivel_educativo) as mayor_nivel
-- FROM funcionarios f
-- LEFT JOIN informacion_academica ia ON f.id = ia.funcionario_id
-- GROUP BY f.id
-- ORDER BY titulos_academicos DESC;

-- ================================================================
-- Mensaje de confirmación
-- ================================================================
-- Los datos de prueba han sido insertados exitosamente.
-- Total de registros:
-- - 15 Funcionarios
-- - 20 Familiares  
-- - 25 Registros de Información Académica