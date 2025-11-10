package org.example.dao;

import org.example.exception.DAOException;
import org.example.exception.FuncionarioNotFoundException;
import org.example.exception.FuncionarioYaExisteException;
import org.example.model.Funcionario;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Implementación en memoria del DAO de Funcionario
 * Utiliza un Map para simular una base de datos
 */
public class FuncionarioDAOImpl implements FuncionarioDAO {
    
    private final Map<String, Funcionario> funcionarios;
    
    public FuncionarioDAOImpl() {
        this.funcionarios = new ConcurrentHashMap<>();
    }
    
    @Override
    public void crear(Funcionario funcionario) throws FuncionarioYaExisteException, DAOException {
        if (funcionario == null) {
            throw new DAOException("El funcionario no puede ser null");
        }
        
        if (funcionario.getNumeroIdentificacion() == null || funcionario.getNumeroIdentificacion().trim().isEmpty()) {
            throw new DAOException("El número de identificación es obligatorio");
        }
        
        String numeroId = funcionario.getNumeroIdentificacion().trim();
        
        if (funcionarios.containsKey(numeroId)) {
            throw new FuncionarioYaExisteException(numeroId);
        }
        
        try {
            funcionarios.put(numeroId, funcionario);
        } catch (Exception e) {
            throw new DAOException("Error al crear el funcionario", e);
        }
    }
    
    @Override
    public Funcionario obtenerPorId(String numeroIdentificacion) throws FuncionarioNotFoundException, DAOException {
        if (numeroIdentificacion == null || numeroIdentificacion.trim().isEmpty()) {
            throw new DAOException("El número de identificación no puede estar vacío");
        }
        
        String numeroId = numeroIdentificacion.trim();
        
        try {
            Funcionario funcionario = funcionarios.get(numeroId);
            if (funcionario == null) {
                throw new FuncionarioNotFoundException(numeroId);
            }
            return funcionario;
        } catch (FuncionarioNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new DAOException("Error al obtener el funcionario", e);
        }
    }
    
    @Override
    public List<Funcionario> obtenerTodos() throws DAOException {
        try {
            return new ArrayList<>(funcionarios.values());
        } catch (Exception e) {
            throw new DAOException("Error al obtener todos los funcionarios", e);
        }
    }
    
    @Override
    public void actualizar(Funcionario funcionario) throws FuncionarioNotFoundException, DAOException {
        if (funcionario == null) {
            throw new DAOException("El funcionario no puede ser null");
        }
        
        if (funcionario.getNumeroIdentificacion() == null || funcionario.getNumeroIdentificacion().trim().isEmpty()) {
            throw new DAOException("El número de identificación es obligatorio");
        }
        
        String numeroId = funcionario.getNumeroIdentificacion().trim();
        
        if (!funcionarios.containsKey(numeroId)) {
            throw new FuncionarioNotFoundException(numeroId);
        }
        
        try {
            funcionarios.put(numeroId, funcionario);
        } catch (Exception e) {
            throw new DAOException("Error al actualizar el funcionario", e);
        }
    }
    
    @Override
    public void eliminar(String numeroIdentificacion) throws FuncionarioNotFoundException, DAOException {
        if (numeroIdentificacion == null || numeroIdentificacion.trim().isEmpty()) {
            throw new DAOException("El número de identificación no puede estar vacío");
        }
        
        String numeroId = numeroIdentificacion.trim();
        
        if (!funcionarios.containsKey(numeroId)) {
            throw new FuncionarioNotFoundException(numeroId);
        }
        
        try {
            funcionarios.remove(numeroId);
        } catch (Exception e) {
            throw new DAOException("Error al eliminar el funcionario", e);
        }
    }
    
    @Override
    public boolean existe(String numeroIdentificacion) throws DAOException {
        if (numeroIdentificacion == null || numeroIdentificacion.trim().isEmpty()) {
            return false;
        }
        
        try {
            return funcionarios.containsKey(numeroIdentificacion.trim());
        } catch (Exception e) {
            throw new DAOException("Error al verificar la existencia del funcionario", e);
        }
    }
    
    /**
     * Método de utilidad para limpiar todos los datos (útil para testing)
     */
    public void limpiarTodos() {
        funcionarios.clear();
    }
    
    /**
     * Método de utilidad para obtener el número total de funcionarios
     */
    public int contarFuncionarios() {
        return funcionarios.size();
    }
}