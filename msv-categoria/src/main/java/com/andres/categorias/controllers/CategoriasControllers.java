package com.andres.categorias.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.andres.categorias.services.CategoriaService;
import com.andres.commons.controllers.CommonController;
import com.andres.commons.dto.CategoriaRequest;
import com.andres.commons.dto.CategoriaResponse;

@RestController
public class CategoriasControllers extends CommonController<CategoriaRequest, CategoriaResponse, CategoriaService> {

	public CategoriasControllers(CategoriaService service) {
		super(service);
	}
	
}
