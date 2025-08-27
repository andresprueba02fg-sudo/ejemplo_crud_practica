package com.andres.gateway.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	SecurityWebFilterChain securityWebFilterChain (ServerHttpSecurity http) {
		http
			.csrf(csrf -> csrf.disable())
			.authorizeExchange(Exchanger -> Exchanger
					.anyExchange().authenticated()
					)
			.oauth2ResourceServer(oauth2 -> oauth2
					.jwt(Customizer.withDefaults()));
		return http.build();
	}
}
