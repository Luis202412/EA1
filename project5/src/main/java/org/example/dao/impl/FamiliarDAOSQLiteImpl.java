package org.example.dao.impl;

import org.example.dao.FamiliarDAO;
import org.example.database.DatabaseManager;
import org.example.exception.DAOException;
import org.example.model.Familiar;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación SQLite del DAO de familiares
 */
public class FamiliarDAOSQLiteImpl implements FamiliarDAO {
    
    private final DatabaseManager dbManager;
    
    public FamiliarDAOSQLiteImpl() {
        this.dbManager = DatabaseManager.getInstance();
    }
    
    @Override
    public void crear(Familiar familiar, String numeroIdFuncionario) throws DAOException {
        String sql = """
            INSERT INTO familiares (funcionario_id, tipo_identificacion, numero_identificacion, 
                                  nombres, apellidos, fecha_nacimiento, parentesco)
            VALUES ((SELECT id FROM funcionarios WHERE numero_identificacion = ?), ?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdFuncionario);
            stmt.setString(2, familiar.getTipoIdentificacion());
            stmt.setString(3, familiar.getNumeroIdentificacion());
            stmt.setString(4, familiar.getNombres());
            stmt.setString(5, familiar.getApellidos());
            stmt.setDate(6, Date.valueOf(familiar.getFechaNacimiento()));
            stmt.setString(7, familiar.getRol());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new DAOException("Error al crear familiar en la base de datos", e);
        }
    }
    
    @Override
    public List<Familiar> obtenerPorFuncionario(String numeroIdFuncionario) throws DAOException {
        String sql = """
            SELECT f.tipo_identificacion, f.numero_identificacion, f.nombres, f.apellidos, 
                   f.fecha_nacimiento, f.parentesco
            FROM familiares f
            JOIN funcionarios func ON f.funcionario_id = func.id
            WHERE func.numero_identificacion = ?
            ORDER BY f.apellidos, f.nombres
            """;
        
        List<Familiar> familiares = new ArrayList<>();
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdFuncionario);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    familiares.add(mapearFamiliar(rs));
                }
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al obtener familiares de la base de datos", e);
        }
        
        return familiares;
    }
    
    @Override
    public Familiar obtenerPorId(String numeroIdentificacion) throws DAOException {
        String sql = """
            SELECT tipo_identificacion, numero_identificacion, nombres, apellidos, 
                   fecha_nacimiento, parentesco
            FROM familiares 
            WHERE numero_identificacion = ?
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdentificacion);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearFamiliar(rs);
                } else {
                    return null;
                }
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al obtener familiar de la base de datos", e);
        }
    }
    
    @Override
    public void actualizar(Familiar familiar) throws DAOException {
        String sql = """
            UPDATE familiares SET 
                tipo_identificacion = ?, nombres = ?, apellidos = ?, 
                fecha_nacimiento = ?, parentesco = ?
            WHERE numero_identificacion = ?
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, familiar.getTipoIdentificacion());
            stmt.setString(2, familiar.getNombres());
            stmt.setString(3, familiar.getApellidos());
            stmt.setDate(4, Date.valueOf(familiar.getFechaNacimiento()));
            stmt.setString(5, familiar.getRol());
            stmt.setString(6, familiar.getNumeroIdentificacion());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new DAOException("Error al actualizar familiar en la base de datos", e);
        }
    }
    
    @Override
    public void eliminar(String numeroIdentificacion) throws DAOException {
        String sql = "DELETE FROM familiares WHERE numero_identificacion = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdentificacion);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new DAOException("Error al eliminar familiar de la base de datos", e);
        }
    }
    
    @Override
    public void eliminarPorFuncionario(String numeroIdFuncionario) throws DAOException {
        String sql = """
            DELETE FROM familiares 
            WHERE funcionario_id = (SELECT id FROM funcionarios WHERE numero_identificacion = ?)
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdFuncionario);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new DAOException("Error al eliminar familiares del funcionario", e);
        }
    }
    
    @Override
    public boolean existe(String numeroIdentificacion) throws DAOException {
        String sql = "SELECT COUNT(*) FROM familiares WHERE numero_identificacion = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroIdentificacion);
            
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            throw new DAOException("Error al verificar existencia de familiar", e);
        }
    }
    
    /**
     * Mapea un ResultSet a un objeto Familiar
     */
    private Familiar mapearFamiliar(ResultSet rs) throws SQLException {
        String tipoId = rs.getString("tipo_identificacion");
        String numeroId = rs.getString("numero_identificacion");
        String nombres = rs.getString("nombres");
        String apellidos = rs.getString("apellidos");
        LocalDate fechaNacimiento = rs.getDate("fecha_nacimiento").toLocalDate();
        String parentesco = rs.getString("parentesco");
        
        return new Familiar(tipoId, numeroId, nombres, apellidos, parentesco, fechaNacimiento, null);
    }
}