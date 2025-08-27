package com.andres.proveedores.controllers;
import org.springframework.web.bind.annotation.RestController;

import com.andres.commons.controllers.CommonController;
import com.andres.commons.dto.ProveedorRequest;
import com.andres.commons.dto.ProveedorResponse;
import com.andres.proveedores.services.ProveedorService;

@RestController
public class ProveedoresControllers extends CommonController<ProveedorRequest, ProveedorResponse, ProveedorService>{

	public ProveedoresControllers(ProveedorService service) {
		super(service);
	}
	
}
