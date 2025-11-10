-- ================================================================
-- Consultas Útiles y Scripts de Mantenimiento
-- Sistema de Gestión de Funcionarios - Universidad Digital de Antioquia
-- Fecha: 6 de noviembre de 2025
-- ================================================================

-- ================================================================
-- CONSULTAS DE ESTADÍSTICAS GENERALES
-- ================================================================

-- 1. Resumen general del sistema
SELECT 'RESUMEN GENERAL DEL SISTEMA' as titulo;
SELECT 
    'Total Funcionarios' as descripcion,
    COUNT(*) as cantidad
FROM funcionarios
UNION ALL
SELECT 
    'Total Familiares',
    COUNT(*)
FROM familiares
UNION ALL
SELECT 
    'Total Registros Académicos',
    COUNT(*)
FROM informacion_academica
UNION ALL
SELECT 
    'Funcionarios con Familia',
    COUNT(DISTINCT funcionario_id)
FROM familiares
UNION ALL
SELECT 
    'Funcionarios con Formación Registrada',
    COUNT(DISTINCT funcionario_id)
FROM informacion_academica;

-- 2. Distribución por género
SELECT 'DISTRIBUCIÓN POR GÉNERO' as titulo;
SELECT 
    CASE sexo 
        WHEN 'M' THEN 'Masculino'
        WHEN 'F' THEN 'Femenino'
    END as genero,
    COUNT(*) as cantidad,
    ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM funcionarios), 2) as porcentaje
FROM funcionarios
GROUP BY sexo;

-- 3. Distribución por estado civil
SELECT 'DISTRIBUCIÓN POR ESTADO CIVIL' as titulo;
SELECT 
    estado_civil,
    COUNT(*) as cantidad,
    ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM funcionarios), 2) as porcentaje
FROM funcionarios
GROUP BY estado_civil
ORDER BY cantidad DESC;

-- 4. Rangos de edad
SELECT 'DISTRIBUCIÓN POR RANGOS DE EDAD' as titulo;
SELECT 
    CASE 
        WHEN edad < 25 THEN '18-24 años'
        WHEN edad < 35 THEN '25-34 años'
        WHEN edad < 45 THEN '35-44 años'
        WHEN edad < 55 THEN '45-54 años'
        ELSE '55+ años'
    END as rango_edad,
    COUNT(*) as cantidad
FROM vista_funcionarios_completa
GROUP BY 
    CASE 
        WHEN edad < 25 THEN '18-24 años'
        WHEN edad < 35 THEN '25-34 años'
        WHEN edad < 45 THEN '35-44 años'
        WHEN edad < 55 THEN '45-54 años'
        ELSE '55+ años'
    END
ORDER BY cantidad DESC;

-- ================================================================
-- CONSULTAS DE INFORMACIÓN FAMILIAR
-- ================================================================

-- 5. Funcionarios con más familiares
SELECT 'FUNCIONARIOS CON MÁS FAMILIARES' as titulo;
SELECT 
    f.nombres || ' ' || f.apellidos as funcionario,
    f.numero_identificacion,
    COUNT(fam.id) as total_familiares
FROM funcionarios f
LEFT JOIN familiares fam ON f.id = fam.funcionario_id
GROUP BY f.id, f.nombres, f.apellidos, f.numero_identificacion
HAVING COUNT(fam.id) > 0
ORDER BY total_familiares DESC, f.nombres;

-- 6. Distribución de roles familiares
SELECT 'DISTRIBUCIÓN DE ROLES FAMILIARES' as titulo;
SELECT 
    rol,
    COUNT(*) as cantidad
FROM familiares
GROUP BY rol
ORDER BY cantidad DESC;

-- 7. Funcionarios sin familiares registrados
SELECT 'FUNCIONARIOS SIN FAMILIARES REGISTRADOS' as titulo;
SELECT 
    f.nombres || ' ' || f.apellidos as funcionario,
    f.numero_identificacion,
    f.telefono
FROM funcionarios f
LEFT JOIN familiares fam ON f.id = fam.funcionario_id
WHERE fam.id IS NULL
ORDER BY f.nombres;

-- ================================================================
-- CONSULTAS DE INFORMACIÓN ACADÉMICA
-- ================================================================

-- 8. Distribución por nivel educativo
SELECT 'DISTRIBUCIÓN POR NIVEL EDUCATIVO' as titulo;
SELECT 
    nivel_educativo,
    COUNT(*) as cantidad_registros,
    COUNT(DISTINCT funcionario_id) as funcionarios_unicos
FROM informacion_academica
GROUP BY nivel_educativo
ORDER BY 
    CASE nivel_educativo
        WHEN 'Primaria' THEN 1
        WHEN 'Bachillerato' THEN 2
        WHEN 'Técnico' THEN 3
        WHEN 'Tecnológico' THEN 4
        WHEN 'Universitario' THEN 5
        WHEN 'Especialización' THEN 6
        WHEN 'Maestría' THEN 7
        WHEN 'Doctorado' THEN 8
    END;

-- 9. Funcionarios con mayor nivel educativo
SELECT 'MAYOR NIVEL EDUCATIVO POR FUNCIONARIO' as titulo;
SELECT 
    f.nombres || ' ' || f.apellidos as funcionario,
    f.numero_identificacion,
    ia.nivel_educativo as mayor_nivel,
    ia.titulo,
    ia.institucion
FROM funcionarios f
INNER JOIN informacion_academica ia ON f.id = ia.funcionario_id
WHERE ia.nivel_educativo = (
    SELECT nivel_educativo
    FROM informacion_academica ia2
    WHERE ia2.funcionario_id = f.id
    ORDER BY 
        CASE ia2.nivel_educativo
            WHEN 'Doctorado' THEN 8
            WHEN 'Maestría' THEN 7
            WHEN 'Especialización' THEN 6
            WHEN 'Universitario' THEN 5
            WHEN 'Tecnológico' THEN 4
            WHEN 'Técnico' THEN 3
            WHEN 'Bachillerato' THEN 2
            WHEN 'Primaria' THEN 1
        END DESC
    LIMIT 1
)
ORDER BY 
    CASE ia.nivel_educativo
        WHEN 'Doctorado' THEN 8
        WHEN 'Maestría' THEN 7
        WHEN 'Especialización' THEN 6
        WHEN 'Universitario' THEN 5
        WHEN 'Tecnológico' THEN 4
        WHEN 'Técnico' THEN 3
        WHEN 'Bachillerato' THEN 2
        WHEN 'Primaria' THEN 1
    END DESC, f.nombres;

-- 10. Instituciones más frecuentes
SELECT 'INSTITUCIONES MÁS FRECUENTES' as titulo;
SELECT 
    institucion,
    COUNT(*) as cantidad_graduados,
    COUNT(DISTINCT funcionario_id) as funcionarios_diferentes
FROM informacion_academica
WHERE graduado = 1
GROUP BY institucion
HAVING COUNT(*) > 1
ORDER BY cantidad_graduados DESC;

-- ================================================================
-- CONSULTAS DE MANTENIMIENTO Y AUDITORÍA
-- ================================================================

-- 11. Funcionarios con datos potencialmente incompletos
SELECT 'FUNCIONARIOS CON POSIBLES DATOS INCOMPLETOS' as titulo;
SELECT 
    f.nombres || ' ' || f.apellidos as funcionario,
    f.numero_identificacion,
    CASE 
        WHEN LENGTH(f.telefono) < 10 THEN 'Teléfono muy corto'
        WHEN f.telefono NOT LIKE '3%' THEN 'Formato teléfono inusual'
        ELSE 'Verificar datos'
    END as observacion
FROM funcionarios f
WHERE 
    LENGTH(f.telefono) < 10 
    OR f.telefono NOT LIKE '3%'
    OR f.direccion = ''
    OR LENGTH(f.direccion) < 10
ORDER BY f.nombres;

-- 12. Registros académicos sin completar
SELECT 'ESTUDIOS EN CURSO O INCOMPLETOS' as titulo;
SELECT 
    f.nombres || ' ' || f.apellidos as funcionario,
    ia.nivel_educativo,
    ia.institucion,
    ia.titulo,
    CASE 
        WHEN ia.fecha_fin IS NULL THEN 'En curso'
        WHEN ia.graduado = 0 THEN 'Incompleto'
    END as estado
FROM funcionarios f
INNER JOIN informacion_academica ia ON f.id = ia.funcionario_id
WHERE ia.fecha_fin IS NULL OR ia.graduado = 0
ORDER BY f.nombres, ia.nivel_educativo;

-- 13. Validación de integridad referencial
SELECT 'VALIDACIÓN DE INTEGRIDAD DE DATOS' as titulo;

-- Verificar familiares huérfanos
SELECT 'Familiares sin funcionario' as problema, COUNT(*) as cantidad
FROM familiares f
LEFT JOIN funcionarios func ON f.funcionario_id = func.id
WHERE func.id IS NULL

UNION ALL

-- Verificar información académica huérfana
SELECT 'Info académica sin funcionario', COUNT(*)
FROM informacion_academica ia
LEFT JOIN funcionarios func ON ia.funcionario_id = func.id
WHERE func.id IS NULL

UNION ALL

-- Verificar duplicados de identificación en familiares
SELECT 'Familiares con ID duplicado', COUNT(*) - COUNT(DISTINCT numero_identificacion)
FROM familiares

UNION ALL

-- Verificar funcionarios sin información básica completa
SELECT 'Funcionarios con datos incompletos', COUNT(*)
FROM funcionarios
WHERE nombres = '' OR apellidos = '' OR direccion = '' OR telefono = '';

-- ================================================================
-- SCRIPTS DE LIMPIEZA Y MANTENIMIENTO
-- ================================================================

-- 14. Limpiar espacios en blanco extras 
/*
UPDATE funcionarios SET 
    nombres = TRIM(nombres),
    apellidos = TRIM(apellidos),
    direccion = TRIM(direccion),
    telefono = TRIM(telefono)
WHERE 
    nombres != TRIM(nombres) OR
    apellidos != TRIM(apellidos) OR
    direccion != TRIM(direccion) OR
    telefono != TRIM(telefono);
*/

-- 15. Actualizar fechas de modificación 
/*
UPDATE funcionarios 
SET fecha_modificacion = CURRENT_TIMESTAMP 
WHERE fecha_modificacion < fecha_creacion;
*/

-- ================================================================
-- CONSULTAS DE EXPORTACIÓN
-- ================================================================

-- 16. Exportar lista completa para respaldo
SELECT 'EXPORTACIÓN COMPLETA PARA RESPALDO' as titulo;
SELECT 
    'FUNCIONARIO' as tipo_registro,
    f.numero_identificacion as identificacion,
    f.nombres || ' ' || f.apellidos as nombre_completo,
    f.telefono,
    f.direccion,
    f.fecha_nacimiento,
    '' as relacion,
    '' as nivel_educativo
FROM funcionarios f

UNION ALL

SELECT 
    'FAMILIAR' as tipo_registro,
    fam.numero_identificacion,
    fam.nombres || ' ' || fam.apellidos,
    COALESCE(fam.telefono, ''),
    '',
    fam.fecha_nacimiento,
    fam.rol,
    ''
FROM familiares fam
INNER JOIN funcionarios f ON fam.funcionario_id = f.id

UNION ALL

SELECT 
    'ACADEMICO' as tipo_registro,
    f.numero_identificacion,
    f.nombres || ' ' || f.apellidos,
    '',
    ia.institucion,
    '',
    ia.titulo,
    ia.nivel_educativo
FROM informacion_academica ia
INNER JOIN funcionarios f ON ia.funcionario_id = f.id

ORDER BY identificacion, tipo_registro;
