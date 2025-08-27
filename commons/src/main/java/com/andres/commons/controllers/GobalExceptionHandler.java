package com.andres.commons.controllers;


import java.util.Map;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.andres.commons.exceptions.EntidadRelacionadaExcepttion;

import feign.FeignException;
import feign.RetryableException;
import jakarta.validation.ConstraintViolationException;

//Responda en caso de que haya una excepciones
@RestControllerAdvice
public class GobalExceptionHandler {
	private static final Logger LOGGER = Logger.getLogger(GobalExceptionHandler.class.getName());
	
	
	//Validar restricciones de anotaciones como @NotNull, @Min, @Max, etc...
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConstrainViolationException(ConstraintViolationException e) {
		LOGGER.log(Level.WARNING, "Violacion de restriccio: " + (e.getCause() != null ? e.getCause() : e.getMessage()));
		return ResponseEntity.badRequest().body(Map.of("Code", HttpStatus.BAD_REQUEST.value(), "response", "violacion de restriccion: " +
		e.getMessage()));
	} 
	
	//Validar restricciones de anotaciones como @NotNull, @Min, @Max, etc...
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
		LOGGER.log(Level.WARNING, "ERROR de validacion de argumentos: " + e.getMessage());
		String mensaje = e.getBindingResult().getFieldErrors().stream().map(err -> err.getField() + ": " + err.getDefaultMessage())
				.findFirst()
				.orElse("Error de validacion");
		return ResponseEntity.badRequest().body(Map.of("code", HttpStatus.BAD_REQUEST.value(), "response", mensaje));
	} 
	
	//No se encontro el recurso solicitado
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<Map<String, Object>> NoSuchElementException(NoSuchElementException e) {
		LOGGER.log(Level.WARNING, "No se encontro informaciona asocioda con el identificador");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("code", HttpStatus.NOT_FOUND.value(), 
				"response", "No se encontro informaciona asocioda con el identificador")); 
	}
	
	//Cualquier otro error que no este registrado
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGerenalException(Exception e) {
		LOGGER.log(Level.SEVERE, "Error interno del servidor: " + (e.getCause() != null ? e.getCause() : e.getMessage()));
		return ResponseEntity.badRequest().body(Map.of("Code", HttpStatus.INTERNAL_SERVER_ERROR.value(), "response", "Error interno del servidor: " +
		e.getMessage()));
	}
	
	// Excepciones Feign genéricas (incluye 404, 401, 403, 503, etc.)
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> handleGenericFeignException(FeignException e) {
        LOGGER.log(Level.SEVERE, "Error en la comunicación Feign: " + e.getMessage());

        int status = e.status() > 0 ? e.status() : HttpStatus.INTERNAL_SERVER_ERROR.value();
        String message = switch (status) {
            case 400 -> "Solicitud incorrecta al servicio remoto.";
            case 401 -> "No autorizado para acceder al servicio remoto.";
            case 403 -> "Acceso prohibido al servicio remoto.";
            case 404 -> "Recurso no encontrado en el servicio remoto.";
            case 503 -> "Servicio remoto no disponible.";
            default -> "Error al comunicarse con el servicio remoto.";
        };

        return ResponseEntity.status(status).body(Map.of(
                "code", status,
                "response", message
        ));
    }

    // Cuando el servicio remoto no responde o está caído
    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<Map<String, Object>> handleRetryable(RetryableException e) {
    	LOGGER.log(Level.SEVERE, "Servicio remoto no disponible o no responde: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                "code", HttpStatus.SERVICE_UNAVAILABLE.value(),
                "response", "El servicio remoto no está disponible o no responde en este momento."
        ));
    }
    
    @ExceptionHandler(EntidadRelacionadaExcepttion.class)
    public ResponseEntity<Map<String, Object>> entidadRelacionadaException(EntidadRelacionadaExcepttion e) {
        LOGGER.log(Level.WARNING, "Error al eliminar el recurso: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                "code", HttpStatus.CONFLICT.value(),
                "response", e.getMessage()
        ));
    }
}
