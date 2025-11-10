-- ================================================================
-- Script de Creación de Base de Datos
-- Sistema de Gestión de Funcionarios - Universidad Digital de Antioquia
-- Fecha: 6 de noviembre de 2025
-- ================================================================

CREATE TABLE IF NOT EXISTS funcionarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    tipo_identificacion VARCHAR(5) NOT NULL CHECK (tipo_identificacion IN ('CC', 'CE', 'TI', 'PA')),
    numero_identificacion VARCHAR(20) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    estado_civil VARCHAR(20) NOT NULL CHECK (estado_civil IN ('Soltero', 'Casado', 'Divorciado', 'Viudo', 'Unión Libre')),
    sexo VARCHAR(1) NOT NULL CHECK (sexo IN ('M', 'F')),
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Crear tabla de familiares
CREATE TABLE IF NOT EXISTS familiares (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    funcionario_id INTEGER NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    tipo_identificacion VARCHAR(5) NOT NULL CHECK (tipo_identificacion IN ('CC', 'CE', 'TI', 'PA', 'RC')),
    numero_identificacion VARCHAR(20) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    rol VARCHAR(30) NOT NULL CHECK (rol IN ('Padre', 'Madre', 'Esposo(a)', 'Hijo(a)', 'Hermano(a)', 'Abuelo(a)', 'Nieto(a)', 'Otro')),
    telefono VARCHAR(15),
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE,
    UNIQUE(funcionario_id, numero_identificacion)
);

-- Crear tabla de información académica
CREATE TABLE IF NOT EXISTS informacion_academica (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    funcionario_id INTEGER NOT NULL,
    nivel_educativo VARCHAR(30) NOT NULL CHECK (nivel_educativo IN ('Primaria', 'Bachillerato', 'Técnico', 'Tecnológico', 'Universitario', 'Especialización', 'Maestría', 'Doctorado')),
    institucion VARCHAR(150) NOT NULL,
    titulo VARCHAR(200) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE,
    graduado BOOLEAN DEFAULT FALSE,
    observaciones TEXT,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE
);

-- ================================================================
-- Índices para mejorar el rendimiento
-- ================================================================

-- Índices en funcionarios
CREATE INDEX IF NOT EXISTS idx_funcionarios_numero_id ON funcionarios(numero_identificacion);
CREATE INDEX IF NOT EXISTS idx_funcionarios_nombres ON funcionarios(nombres, apellidos);
CREATE INDEX IF NOT EXISTS idx_funcionarios_fecha_nacimiento ON funcionarios(fecha_nacimiento);

-- Índices en familiares
CREATE INDEX IF NOT EXISTS idx_familiares_funcionario_id ON familiares(funcionario_id);
CREATE INDEX IF NOT EXISTS idx_familiares_numero_id ON familiares(numero_identificacion);
CREATE INDEX IF NOT EXISTS idx_familiares_rol ON familiares(rol);

-- Índices en información académica
CREATE INDEX IF NOT EXISTS idx_info_academica_funcionario_id ON informacion_academica(funcionario_id);
CREATE INDEX IF NOT EXISTS idx_info_academica_nivel ON informacion_academica(nivel_educativo);
CREATE INDEX IF NOT EXISTS idx_info_academica_graduado ON informacion_academica(graduado);

-- ================================================================
-- Triggers para mantener fecha de modificación actualizada
-- ================================================================

-- Trigger para funcionarios
CREATE TRIGGER IF NOT EXISTS update_funcionarios_timestamp 
    AFTER UPDATE ON funcionarios
BEGIN
    UPDATE funcionarios 
    SET fecha_modificacion = CURRENT_TIMESTAMP 
    WHERE id = NEW.id;
END;

-- ================================================================
-- Vistas útiles para consultas frecuentes
-- ================================================================

-- Vista para funcionarios con estadísticas de familiares
CREATE VIEW IF NOT EXISTS vista_funcionarios_completa AS
SELECT 
    f.id,
    f.tipo_identificacion,
    f.numero_identificacion,
    f.nombres,
    f.apellidos,
    f.nombres || ' ' || f.apellidos AS nombre_completo,
    f.estado_civil,
    f.sexo,
    f.direccion,
    f.telefono,
    f.fecha_nacimiento,
    (julianday('now') - julianday(f.fecha_nacimiento)) / 365.25 AS edad,
    COUNT(fam.id) AS total_familiares,
    f.fecha_creacion,
    f.fecha_modificacion
FROM funcionarios f
LEFT JOIN familiares fam ON f.id = fam.funcionario_id
GROUP BY f.id, f.tipo_identificacion, f.numero_identificacion, f.nombres, f.apellidos, 
         f.estado_civil, f.sexo, f.direccion, f.telefono, f.fecha_nacimiento, 
         f.fecha_creacion, f.fecha_modificacion;

-- Vista para información académica resumida
CREATE VIEW IF NOT EXISTS vista_info_academica_resumida AS
SELECT 
    f.numero_identificacion,
    f.nombres || ' ' || f.apellidos AS nombre_funcionario,
    ia.nivel_educativo,
    ia.institucion,
    ia.titulo,
    ia.graduado,
    CASE 
        WHEN ia.fecha_fin IS NULL THEN 'En curso'
        WHEN ia.graduado = 1 THEN 'Graduado'
        ELSE 'Incompleto'
    END AS estado_estudio
FROM funcionarios f
INNER JOIN informacion_academica ia ON f.id = ia.funcionario_id
ORDER BY f.nombres, ia.nivel_educativo;

-- ================================================================
-- Validaciones adicionales mediante triggers
-- ================================================================

-- Validar que la fecha de nacimiento sea válida (no futura)
CREATE TRIGGER IF NOT EXISTS validate_fecha_nacimiento_funcionarios
    BEFORE INSERT ON funcionarios
BEGIN
    SELECT
        CASE
            WHEN NEW.fecha_nacimiento > DATE('now') THEN
                RAISE(ABORT, 'La fecha de nacimiento no puede ser futura')
        END;
END;

-- Validar que la fecha de nacimiento de familiares sea válida
CREATE TRIGGER IF NOT EXISTS validate_fecha_nacimiento_familiares
    BEFORE INSERT ON familiares
BEGIN
    SELECT
        CASE
            WHEN NEW.fecha_nacimiento > DATE('now') THEN
                RAISE(ABORT, 'La fecha de nacimiento del familiar no puede ser futura')
        END;
END;

-- Validar fechas de información académica
CREATE TRIGGER IF NOT EXISTS validate_fechas_info_academica
    BEFORE INSERT ON informacion_academica
BEGIN
    SELECT
        CASE
            WHEN NEW.fecha_inicio > DATE('now') THEN
                RAISE(ABORT, 'La fecha de inicio no puede ser futura')
            WHEN NEW.fecha_fin IS NOT NULL AND NEW.fecha_fin < NEW.fecha_inicio THEN
                RAISE(ABORT, 'La fecha de fin no puede ser anterior a la fecha de inicio')
        END;
END;

-- ================================================================
-- Configuración de la base de datos
-- ================================================================

-- Habilitar restricciones de clave foránea
PRAGMA foreign_keys = ON;

-- Configurar para mejor rendimiento
PRAGMA journal_mode = WAL;
PRAGMA synchronous = NORMAL;
PRAGMA cache_size = 10000;
PRAGMA temp_store = memory;
