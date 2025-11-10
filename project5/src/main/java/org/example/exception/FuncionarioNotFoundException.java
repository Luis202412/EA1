package org.example.exception;

/**
 * Excepción lanzada cuando un funcionario no es encontrado
 */
public class FuncionarioNotFoundException extends Exception {
    
    public FuncionarioNotFoundException(String numeroIdentificacion) {
        super("Funcionario con identificación " + numeroIdentificacion + " no encontrado");
    }
    
    public FuncionarioNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}