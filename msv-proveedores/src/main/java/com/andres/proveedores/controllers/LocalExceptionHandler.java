package com.andres.proveedores.controllers;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class LocalExceptionHandler {
	
	private final Logger LOGGER = Logger.getLogger(LocalExceptionHandler.class.getName());
	
	//Error en la integridad de los datos, FK, UNQUE, etc...
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, Object>> handleDataIntegrityViolationException(DataIntegrityViolationException e) {
		LOGGER.log(Level.SEVERE, "Violacion de restriccio: " + (e.getCause() != null ? e.getCause() : e.getMessage()));
		return ResponseEntity.badRequest().body(Map.of("Code", HttpStatus.BAD_REQUEST.value(), "response", "violacion de restriccion: " +
		e.getMessage()));
	} 
}
