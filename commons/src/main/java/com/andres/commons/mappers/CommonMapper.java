package com.andres.commons.mappers;

public abstract class CommonMapper <RQ, RS, E> {
	
	public abstract RS entityToResponse(E request);
	public abstract E requestToEntity(RQ request);
}
