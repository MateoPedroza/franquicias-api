package com.franquicias.exception;

/**
 * Excepción personalizada que se lanza cuando se intenta crear o actualizar
 * un recurso con un valor que ya existe en el sistema (ej: nombre duplicado).
 * 
 * Esta excepción es capturada por el GlobalExceptionHandler y se convierte
 * en una respuesta HTTP 409 (CONFLICT).
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
public class DuplicateResourceException extends RuntimeException {
    
    /**
     * Construye una nueva excepción con el mensaje especificado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public DuplicateResourceException(String message) {
        super(message);
    }
}

