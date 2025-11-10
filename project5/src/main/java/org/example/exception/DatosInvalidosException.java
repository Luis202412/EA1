package org.example.exception;

/**
 * Excepción lanzada cuando los datos de un funcionario no son válidos
 */
public class DatosInvalidosException extends Exception {
    
    public DatosInvalidosException(String message) {
        super("Datos inválidos: " + message);
    }
    
    public DatosInvalidosException(String message, Throwable cause) {
        super("Datos inválidos: " + message, cause);
    }
}