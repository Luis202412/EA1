-- ================================================================
-- Script de Inicialización Completa de la Base de Datos
-- Sistema de Gestión de Funcionarios - Universidad Digital de Antioquia
-- Fecha: 6 de noviembre de 2025
-- ================================================================

.echo on
.headers on

-- Mostrar información de la base de datos
SELECT 'Iniciando configuración de la base de datos...' as mensaje;

-- Ejecutar script de creación
.read create_database.sql

SELECT 'Estructura de base de datos creada exitosamente.' as mensaje;

-- Ejecutar script de población de datos
.read insert_sample_data.sql

SELECT 'Datos de prueba insertados exitosamente.' as mensaje;

-- Verificar la instalación
SELECT 'TABLA' as categoria, 'FUNCIONARIOS' as nombre, COUNT(*) as total FROM funcionarios
UNION ALL
SELECT 'TABLA', 'FAMILIARES', COUNT(*) FROM familiares  
UNION ALL
SELECT 'TABLA', 'INFORMACION_ACADEMICA', COUNT(*) FROM informacion_academica
UNION ALL
SELECT 'VISTA', 'VISTA_FUNCIONARIOS_COMPLETA', COUNT(*) FROM vista_funcionarios_completa
UNION ALL
SELECT 'VISTA', 'VISTA_INFO_ACADEMICA_RESUMIDA', COUNT(*) FROM vista_info_academica_resumida;

SELECT 'Base de datos configurada y lista para usar.' as mensaje;

-- ================================================================
-- Instrucciones de uso:
-- ================================================================
-- 
-- Para ejecutar este script desde la línea de comandos:
-- sqlite3 funcionarios.db < init_database.sql
--
-- Para ejecutar desde SQLite interactivo:
-- .read init_database.sql
--
-- ================================================================