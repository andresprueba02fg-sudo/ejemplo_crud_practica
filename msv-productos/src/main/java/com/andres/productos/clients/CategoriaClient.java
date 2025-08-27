package com.andres.productos.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.andres.commons.configuration.FeignClientConfig;
import com.andres.commons.dto.CategoriaResponse;

@FeignClient(name = "msv-categorias", configuration = FeignClientConfig.class)
public interface CategoriaClient {
	
	@GetMapping("/{id}")
	CategoriaResponse getCategoriaById (@PathVariable Long id);
}
