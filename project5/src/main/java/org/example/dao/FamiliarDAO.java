package org.example.dao;

import org.example.exception.DAOException;
import org.example.model.Familiar;

import java.util.List;

/**
 * Interfaz DAO para la gestión de familiares
 */
public interface FamiliarDAO {
    
    /**
     * Crea un nuevo familiar
     */
    void crear(Familiar familiar, String numeroIdFuncionario) throws DAOException;
    
    /**
     * Obtiene todos los familiares de un funcionario
     */
    List<Familiar> obtenerPorFuncionario(String numeroIdFuncionario) throws DAOException;
    
    /**
     * Obtiene un familiar por su número de identificación
     */
    Familiar obtenerPorId(String numeroIdentificacion) throws DAOException;
    
    /**
     * Actualiza los datos de un familiar
     */
    void actualizar(Familiar familiar) throws DAOException;
    
    /**
     * Elimina un familiar
     */
    void eliminar(String numeroIdentificacion) throws DAOException;
    
    /**
     * Elimina todos los familiares de un funcionario
     */
    void eliminarPorFuncionario(String numeroIdFuncionario) throws DAOException;
    
    /**
     * Verifica si existe un familiar con el número de identificación dado
     */
    boolean existe(String numeroIdentificacion) throws DAOException;
}