package com.franquicias.exception;

/**
 * Excepción personalizada que se lanza cuando se intenta acceder a un recurso
 * que no existe en el sistema.
 * 
 * Esta excepción es capturada por el GlobalExceptionHandler y se convierte
 * en una respuesta HTTP 404 (NOT FOUND).
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Construye una nueva excepción con el mensaje especificado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

