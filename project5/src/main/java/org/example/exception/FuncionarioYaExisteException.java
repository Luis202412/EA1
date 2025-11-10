package org.example.exception;

/**
 * Excepción lanzada cuando se intenta crear un funcionario que ya existe
 */
public class FuncionarioYaExisteException extends Exception {
    
    public FuncionarioYaExisteException(String numeroIdentificacion) {
        super("Ya existe un funcionario con identificación " + numeroIdentificacion);
    }
    
    public FuncionarioYaExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}