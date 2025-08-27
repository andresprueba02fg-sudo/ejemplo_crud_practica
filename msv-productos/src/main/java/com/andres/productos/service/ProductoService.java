package com.andres.productos.service;


import com.andres.commons.dto.ProductoRequest;
import com.andres.commons.dto.ProductoResponse;
import com.andres.commons.services.CommonService;

public interface ProductoService extends CommonService<ProductoRequest, ProductoResponse> {
	boolean categoriaIsPresent (Long id);
	
	boolean proveedorIsPresent (Long id);
}
