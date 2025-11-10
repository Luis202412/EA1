package org.example.dao;

import org.example.exception.DAOException;
import org.example.model.InformacionAcademica;

import java.util.List;

/**
 * Interfaz DAO para la gestión de información académica
 */
public interface InformacionAcademicaDAO {
    
    /**
     * Crea una nueva información académica
     */
    void crear(InformacionAcademica informacion, String numeroIdFuncionario) throws DAOException;
    
    /**
     * Obtiene toda la información académica de un funcionario
     */
    List<InformacionAcademica> obtenerPorFuncionario(String numeroIdFuncionario) throws DAOException;
    
    /**
     * Obtiene información académica por ID
     */
    InformacionAcademica obtenerPorId(int id) throws DAOException;
    
    /**
     * Actualiza información académica
     */
    void actualizar(InformacionAcademica informacion) throws DAOException;
    
    /**
     * Elimina información académica
     */
    void eliminar(int id) throws DAOException;
    
    /**
     * Elimina toda la información académica de un funcionario
     */
    void eliminarPorFuncionario(String numeroIdFuncionario) throws DAOException;
}