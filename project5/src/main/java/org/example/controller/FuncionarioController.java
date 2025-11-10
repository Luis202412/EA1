package org.example.controller;

import org.example.dao.FuncionarioDAO;
import org.example.dao.impl.FuncionarioDAOSQLiteImpl;
import org.example.exception.DAOException;
import org.example.exception.DatosInvalidosException;
import org.example.exception.FuncionarioNotFoundException;
import org.example.exception.FuncionarioYaExisteException;
import org.example.model.Funcionario;
import org.example.util.ValidadorDatos;

import java.util.List;

/**
 * Controlador para la gestión de funcionarios
 * Maneja la lógica de negocio y coordina entre la vista y el DAO
 */
public class FuncionarioController {
    
    private FuncionarioDAO funcionarioDAO;
    
    public FuncionarioController() {
        this.funcionarioDAO = new FuncionarioDAOSQLiteImpl();
    }
    
    /**
     * Crear un nuevo funcionario
     */
    public void crearFuncionario(Funcionario funcionario) throws DatosInvalidosException, FuncionarioYaExisteException, DAOException {
        ValidadorDatos.validarFuncionario(funcionario);
        
        normalizarDatosFuncionario(funcionario);
        
        funcionarioDAO.crear(funcionario);
    }
    
    /**
     * Obtener un funcionario por ID
     */
    public Funcionario obtenerFuncionario(String numeroIdentificacion) throws FuncionarioNotFoundException, DAOException {
        return funcionarioDAO.obtenerPorId(numeroIdentificacion);
    }
    
    /**
     * Obtener todos los funcionarios
     */
    public List<Funcionario> obtenerTodosFuncionarios() throws DAOException {
        return funcionarioDAO.obtenerTodos();
    }
    
    /**
     * Actualizar un funcionario existente
     */
    public void actualizarFuncionario(Funcionario funcionario) throws DatosInvalidosException, FuncionarioNotFoundException, DAOException {
        ValidadorDatos.validarFuncionario(funcionario);
        
        normalizarDatosFuncionario(funcionario);
        
        funcionarioDAO.actualizar(funcionario);
    }
    
    /**
     * Eliminar un funcionario
     */
    public void eliminarFuncionario(String numeroIdentificacion) throws FuncionarioNotFoundException, DAOException {
        funcionarioDAO.eliminar(numeroIdentificacion);
    }
    
    /**
     * Verificar si existe un funcionario
     */
    public boolean existeFuncionario(String numeroIdentificacion) throws DAOException {
        return funcionarioDAO.existe(numeroIdentificacion);
    }
    
    /**
     * Normaliza los datos del funcionario
     */
    private void normalizarDatosFuncionario(Funcionario funcionario) {
        if (funcionario.getTipoIdentificacion() != null) {
            funcionario.setTipoIdentificacion(funcionario.getTipoIdentificacion().trim().toUpperCase());
        }
        
        if (funcionario.getNumeroIdentificacion() != null) {
            funcionario.setNumeroIdentificacion(funcionario.getNumeroIdentificacion().trim());
        }
        
        if (funcionario.getNombres() != null) {
            funcionario.setNombres(ValidadorDatos.normalizarTexto(funcionario.getNombres()));
        }
        
        if (funcionario.getApellidos() != null) {
            funcionario.setApellidos(ValidadorDatos.normalizarTexto(funcionario.getApellidos()));
        }
        
        if (funcionario.getEstadoCivil() != null) {
            funcionario.setEstadoCivil(funcionario.getEstadoCivil().trim());
        }
        
        if (funcionario.getSexo() != null) {
            funcionario.setSexo(funcionario.getSexo().trim().toUpperCase());
        }
        
        if (funcionario.getDireccion() != null) {
            funcionario.setDireccion(ValidadorDatos.normalizarTexto(funcionario.getDireccion()));
        }
        
        if (funcionario.getTelefono() != null) {
            funcionario.setTelefono(funcionario.getTelefono().trim());
        }
    }
}