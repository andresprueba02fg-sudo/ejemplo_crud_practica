package com.andres.proveedores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.andres.proveedores", "com.andres.commons"})
public class MsvProveedoresApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvProveedoresApplication.class, args);
	}
}
