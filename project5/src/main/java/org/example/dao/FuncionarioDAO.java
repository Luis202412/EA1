package org.example.dao;

import org.example.exception.DAOException;
import org.example.exception.FuncionarioNotFoundException;
import org.example.exception.FuncionarioYaExisteException;
import org.example.model.Funcionario;

import java.util.List;

/**
 * Interfaz DAO para operaciones CRUD de Funcionario
 */
public interface FuncionarioDAO {
    
    /**
     * Crear un nuevo funcionario
     * @param funcionario El funcionario a crear
     * @throws FuncionarioYaExisteException si ya existe un funcionario con la misma identificación
     * @throws DAOException si ocurre un error en la operación
     */
    void crear(Funcionario funcionario) throws FuncionarioYaExisteException, DAOException;
    
    /**
     * Obtener un funcionario por su número de identificación
     * @param numeroIdentificacion El número de identificación del funcionario
     * @return El funcionario encontrado
     * @throws FuncionarioNotFoundException si el funcionario no existe
     * @throws DAOException si ocurre un error en la operación
     */
    Funcionario obtenerPorId(String numeroIdentificacion) throws FuncionarioNotFoundException, DAOException;
    
    /**
     * Obtener todos los funcionarios
     * @return Lista de todos los funcionarios
     * @throws DAOException si ocurre un error en la operación
     */
    List<Funcionario> obtenerTodos() throws DAOException;
    
    /**
     * Actualizar un funcionario existente
     * @param funcionario El funcionario con los datos actualizados
     * @throws FuncionarioNotFoundException si el funcionario no existe
     * @throws DAOException si ocurre un error en la operación
     */
    void actualizar(Funcionario funcionario) throws FuncionarioNotFoundException, DAOException;
    
    /**
     * Eliminar un funcionario por su número de identificación
     * @param numeroIdentificacion El número de identificación del funcionario a eliminar
     * @throws FuncionarioNotFoundException si el funcionario no existe
     * @throws DAOException si ocurre un error en la operación
     */
    void eliminar(String numeroIdentificacion) throws FuncionarioNotFoundException, DAOException;
    
    /**
     * Verificar si existe un funcionario con el número de identificación dado
     * @param numeroIdentificacion El número de identificación a verificar
     * @return true si existe, false en caso contrario
     * @throws DAOException si ocurre un error en la operación
     */
    boolean existe(String numeroIdentificacion) throws DAOException;
}