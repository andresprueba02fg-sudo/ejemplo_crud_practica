package com.andres.commons.dto;

import java.util.Set;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


//No es necesario esto pero es requerido
public record ProductoRequest(
		//Validarlos
		@NotBlank(message = "El nombre no puede estar nulo o estar vacio")
		@Size(min = 1, max = 30, message = "El nombre no debe de tener mas de 30 caracteres")
		String nombre, 
		@NotBlank(message = "El nombre no puede estar nulo o estar vacio")
		@Size(min = 1, max = 50, message = "La descripcion no debe de tener maximo 50 caracteres")
		String descripcion,
		
		@NotNull(message = "El precio es requerido")
		@Positive(message = "El precio debe de ser positivo")
		Double precio,
		
		@NotNull(message = "El stock es requerido")
		@Min(message = "El precio debe ser positivo ", value = 0)
		Integer stock,
		
		@NotNull(message = "La categoria es requerida")
		@Positive(message = "El precio debe ser positivo ")
		Long idCategoria,
		
		@NotNull(message = "Los proveedores son requeridos")
		@Size(min = 1, message = "Debe haber al menos 1 proveedor")
		Set<Long> idProveedores
) {}
