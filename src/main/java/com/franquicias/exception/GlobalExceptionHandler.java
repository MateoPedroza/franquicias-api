package com.franquicias.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para toda la aplicación.
 * 
 * Este componente centraliza el manejo de todas las excepciones que pueden ocurrir
 * en los controladores, convirtiéndolas en respuestas HTTP apropiadas con
 * formato JSON consistente.
 * 
 * Utiliza la anotación @RestControllerAdvice para interceptar excepciones
 * de todos los controladores REST de la aplicación.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de tipo ResourceNotFoundException.
     * 
     * Se lanza cuando se intenta acceder a un recurso que no existe.
     * 
     * @param ex Excepción capturada
     * @return ResponseEntity con código HTTP 404 (NOT FOUND) y detalles del error
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja excepciones de tipo DuplicateResourceException.
     * 
     * Se lanza cuando se intenta crear o actualizar un recurso con un valor duplicado
     * (ej: nombre de franquicia ya existente).
     * 
     * @param ex Excepción capturada
     * @return ResponseEntity con código HTTP 409 (CONFLICT) y detalles del error
     */
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateResourceException(DuplicateResourceException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    /**
     * Maneja excepciones de validación de Spring (@Valid).
     * 
     * Se lanza cuando los datos enviados en el request body no cumplen
     * con las validaciones definidas en las anotaciones de las entidades.
     * 
     * @param ex Excepción de validación capturada
     * @return ResponseEntity con código HTTP 400 (BAD REQUEST) y detalles de cada campo con error
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> errors = new HashMap<>();
        Map<String, String> fieldErrors = new HashMap<>();
        
        // Extraer todos los errores de validación por campo
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            fieldErrors.put(fieldName, errorMessage);
        });
        
        // Construir respuesta con estructura consistente
        errors.put("status", HttpStatus.BAD_REQUEST.value());
        errors.put("message", "Error de validación");
        errors.put("errors", fieldErrors);  // Mapa con errores por campo
        errors.put("timestamp", LocalDateTime.now());
        
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja excepciones de tipo IllegalArgumentException.
     * 
     * Se lanza cuando se proporcionan argumentos inválidos (ej: stock negativo,
     * nombre vacío, IDs que no coinciden).
     * 
     * @param ex Excepción capturada
     * @return ResponseEntity con código HTTP 400 (BAD REQUEST) y detalles del error
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja cualquier otra excepción no capturada por los manejadores específicos.
     * 
     * Este es el manejador de último recurso para excepciones inesperadas.
     * 
     * @param ex Excepción genérica capturada
     * @return ResponseEntity con código HTTP 500 (INTERNAL SERVER ERROR) y detalles del error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Error interno del servidor: " + ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Clase interna que representa la estructura estándar de respuesta de error.
     * 
     * Todas las respuestas de error siguen este formato consistente:
     * - status: Código HTTP del error
     * - message: Mensaje descriptivo del error
     * - timestamp: Fecha y hora en que ocurrió el error
     */
    public static class ErrorResponse {
        private int status;
        private String message;
        private LocalDateTime timestamp;

        /**
         * Construye una respuesta de error.
         * 
         * @param status Código HTTP del error
         * @param message Mensaje descriptivo del error
         * @param timestamp Fecha y hora del error
         */
        public ErrorResponse(int status, String message, LocalDateTime timestamp) {
            this.status = status;
            this.message = message;
            this.timestamp = timestamp;
        }

        // Getters y Setters
        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
    }
}

