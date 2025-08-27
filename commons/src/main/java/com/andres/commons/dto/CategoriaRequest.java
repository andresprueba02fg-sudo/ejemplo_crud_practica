package com.andres.commons.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(
		//Validarlos
		@NotBlank(message = "El nombre no puede estar nulo o estar vacio")
		@Size(min = 1, max = 30, message = "El nombre no debe de tener mas de 30 caracteres")
		String nombre, 
		@NotBlank(message = "El nombre no puede estar nulo o estar vacio")
		@Size(min = 1, max = 50, message = "La descripcion no debe de tener maximo 50 caracteres")
		String descripcion
) {}
