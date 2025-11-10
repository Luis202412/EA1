package org.example.dao.impl;

import org.example.dao.FuncionarioDAO;
import org.example.database.DatabaseManager;
import org.example.exception.DAOException;
import org.example.exception.FuncionarioNotFoundException;
import org.example.exception.FuncionarioYaExisteException;
import org.example.model.Funcionario;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación SQLite del DAO de funcionarios
 */
public class FuncionarioDAOSQLiteImpl implements FuncionarioDAO {
    
    private final DatabaseManager dbManager;
    
    public FuncionarioDAOSQLiteImpl() {
        this.dbManager = DatabaseManager.getInstance();
    }
    
    @Override
    public void crear(Funcionario funcionario) throws DAOException, FuncionarioYaExisteException {
        String sql = """
            INSERT INTO funcionarios (tipo_identificacion, numero_identificacion, nombres, 
                                    apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, funcionario.getTipoIdentificacion());
            stmt.setString(2, funcionario.getNumeroIdentificacion());
            stmt.setString(3, funcionario.getNombres());
            stmt.setString(4, funcionario.getApellidos());
            stmt.setString(5, funcionario.getEstadoCivil());
            stmt.setString(6, funcionario.getSexo());
            stmt.setString(7, funcionario.getDireccion());
            stmt.setString(8, funcionario.getTelefono());
            stmt.setDate(9, Date.valueOf(funcionario.getFechaNacimiento()));
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            if (e.getErrorCode() == 19 || e.getMessage().contains("UNIQUE constraint failed")) {
                throw new FuncionarioYaExisteException("Ya existe un funcionario con el número de identificación: " 
                                                     + funcionario.getNumeroIdentificacion());
            }
            throw new DAOException("Error al crear funcionario en la base de datos", e);
        }
    }
    
    @Override
    public Funcionario obtenerPorId(String numeroIdentificacion) throws DAOException, FuncionarioNotFoundException {
        String sql = """
            SELECT tipo_identificacion, numero_identificacion, nombres, apellidos, 
                   estado_civil, sexo, direccion, telefono, fecha_nacimiento
            FROM funcionarios 
            WHERE numero_identificacion = ?
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdentificacion);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearFuncionario(rs);
                } else {
                    throw new FuncionarioNotFoundException("No se encontró funcionario con ID: " + numeroIdentificacion);
                }
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al obtener funcionario de la base de datos", e);
        }
    }
    
    @Override
    public List<Funcionario> obtenerTodos() throws DAOException {
        String sql = """
            SELECT tipo_identificacion, numero_identificacion, nombres, apellidos, 
                   estado_civil, sexo, direccion, telefono, fecha_nacimiento
            FROM funcionarios 
            ORDER BY apellidos, nombres
            """;
        
        List<Funcionario> funcionarios = new ArrayList<>();
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                funcionarios.add(mapearFuncionario(rs));
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al obtener funcionarios de la base de datos", e);
        }
        
        return funcionarios;
    }
    
    @Override
    public void actualizar(Funcionario funcionario) throws DAOException, FuncionarioNotFoundException {
        String sql = """
            UPDATE funcionarios SET 
                tipo_identificacion = ?, nombres = ?, apellidos = ?, estado_civil = ?, 
                sexo = ?, direccion = ?, telefono = ?, fecha_nacimiento = ?,
                fecha_actualizacion = CURRENT_TIMESTAMP
            WHERE numero_identificacion = ?
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, funcionario.getTipoIdentificacion());
            stmt.setString(2, funcionario.getNombres());
            stmt.setString(3, funcionario.getApellidos());
            stmt.setString(4, funcionario.getEstadoCivil());
            stmt.setString(5, funcionario.getSexo());
            stmt.setString(6, funcionario.getDireccion());
            stmt.setString(7, funcionario.getTelefono());
            stmt.setDate(8, Date.valueOf(funcionario.getFechaNacimiento()));
            stmt.setString(9, funcionario.getNumeroIdentificacion());
            
            int filasAfectadas = stmt.executeUpdate();
            
            if (filasAfectadas == 0) {
                throw new FuncionarioNotFoundException("No se encontró funcionario con ID: " + funcionario.getNumeroIdentificacion());
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al actualizar funcionario en la base de datos", e);
        }
    }
    
    @Override
    public void eliminar(String numeroIdentificacion) throws DAOException, FuncionarioNotFoundException {
        String sql = "DELETE FROM funcionarios WHERE numero_identificacion = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdentificacion);
            
            int filasAfectadas = stmt.executeUpdate();
            
            if (filasAfectadas == 0) {
                throw new FuncionarioNotFoundException("No se encontró funcionario con ID: " + numeroIdentificacion);
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al eliminar funcionario de la base de datos", e);
        }
    }
    
    @Override
    public boolean existe(String numeroIdentificacion) throws DAOException {
        String sql = "SELECT COUNT(*) FROM funcionarios WHERE numero_identificacion = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdentificacion);
            
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al verificar existencia de funcionario", e);
        }
    }
    
    /**
     * Mapea un ResultSet a un objeto Funcionario
     */
    private Funcionario mapearFuncionario(ResultSet rs) throws SQLException {
        String tipoId = rs.getString("tipo_identificacion");
        String numeroId = rs.getString("numero_identificacion");
        String nombres = rs.getString("nombres");
        String apellidos = rs.getString("apellidos");
        String estadoCivil = rs.getString("estado_civil");
        String sexo = rs.getString("sexo");
        String direccion = rs.getString("direccion");
        String telefono = rs.getString("telefono");
        LocalDate fechaNacimiento = rs.getDate("fecha_nacimiento").toLocalDate();
        
        return new Funcionario(tipoId, numeroId, nombres, apellidos, estadoCivil, sexo, direccion, telefono, fechaNacimiento);
    }
}