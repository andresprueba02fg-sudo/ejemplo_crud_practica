package com.andres.categorias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.andres.categorias", "com.andres.commons"})
public class MsvCategoriaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvCategoriaApplication.class, args);
	}

}
