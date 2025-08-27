package com.andres.productos.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.andres.commons.configuration.FeignClientConfig;
import com.andres.commons.dto.ProveedorResponse;

@FeignClient(name = "msv-proveedores", configuration = FeignClientConfig.class)
public interface ProveedorClient {
	
	@GetMapping("/{id}")
	ProveedorResponse getProvedorById(@PathVariable Long id);
}
