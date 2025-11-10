package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Gestor de la base de datos SQLite
 */
public class DatabaseManager {
    
    private static final String DATABASE_URL = "jdbc:sqlite:hr_database.db";
    private static DatabaseManager instance;
    
    private DatabaseManager() {
        try {
            Class.forName("org.sqlite.JDBC");
            initializeDatabase();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar el driver de SQLite", e);
        }
    }
    
    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
    
    /**
     * Obtiene una conexión a la base de datos
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }
    
    /**
     * Inicializa la base de datos creando las tablas necesarias
     */
    private void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            String createFuncionariosTable = """
                CREATE TABLE IF NOT EXISTS funcionarios (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tipo_identificacion VARCHAR(5) NOT NULL,
                    numero_identificacion VARCHAR(20) NOT NULL UNIQUE,
                    nombres VARCHAR(100) NOT NULL,
                    apellidos VARCHAR(100) NOT NULL,
                    estado_civil VARCHAR(20) NOT NULL,
                    sexo CHAR(1) NOT NULL,
                    direccion VARCHAR(200) NOT NULL,
                    telefono VARCHAR(20) NOT NULL,
                    fecha_nacimiento DATE NOT NULL,
                    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )""";
            
            String createFamiliaresTable = """
                CREATE TABLE IF NOT EXISTS familiares (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    funcionario_id INTEGER NOT NULL,
                    tipo_identificacion VARCHAR(5) NOT NULL,
                    numero_identificacion VARCHAR(20) NOT NULL,
                    nombres VARCHAR(100) NOT NULL,
                    apellidos VARCHAR(100) NOT NULL,
                    fecha_nacimiento DATE NOT NULL,
                    parentesco VARCHAR(30) NOT NULL,
                    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE,
                    UNIQUE(numero_identificacion)
                )""";
            
            String createInformacionAcademicaTable = """
                CREATE TABLE IF NOT EXISTS informacion_academica (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    funcionario_id INTEGER NOT NULL,
                    nivel_educativo VARCHAR(50) NOT NULL,
                    institucion VARCHAR(200) NOT NULL,
                    titulo VARCHAR(200) NOT NULL,
                    fecha_inicio DATE NOT NULL,
                    fecha_fin DATE,
                    en_curso BOOLEAN DEFAULT 0,
                    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE
                )""";
            
            stmt.execute(createFuncionariosTable);
            stmt.execute(createFamiliaresTable);
            stmt.execute(createInformacionAcademicaTable);
            
            System.out.println("✅ Base de datos inicializada correctamente");
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al inicializar la base de datos", e);
        }
    }
    
    /**
     * Cierra la conexión de manera segura
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}