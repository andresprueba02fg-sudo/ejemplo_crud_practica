package com.andres.oauth.dto;

public record LoginRequest(
		String username,
		String password
) {}
