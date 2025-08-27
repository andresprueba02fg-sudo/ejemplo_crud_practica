package com.andres.categorias.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.andres.commons.configuration.FeignClientConfig;

@FeignClient(name = "msv-productos", configuration = FeignClientConfig.class)
public interface ProductoClient {
	@GetMapping("/id-categoria/{id}")
	boolean categoriasIsPresents(@PathVariable Long id);
}
