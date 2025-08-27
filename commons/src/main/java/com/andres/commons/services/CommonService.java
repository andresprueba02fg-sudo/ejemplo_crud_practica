package com.andres.commons.services;

import java.util.List;


public interface CommonService <RQ, RS> {
	
	//UN CRUD
	List<RS> listar();
	
	RS insertar(RQ request);
	
	RS actulizar(RQ request, Long id);
	
	RS eliminar(Long id);

	RS obtenerPorId(Long id);
}
