package com.andres.categorias.mappers;

import org.springframework.stereotype.Component;

import com.andres.categorias.entities.Categoria;
import com.andres.commons.dto.CategoriaRequest;
import com.andres.commons.dto.CategoriaResponse;
import com.andres.commons.mappers.CommonMapper;

@Component
public class CategoriaMapper extends CommonMapper<CategoriaRequest, CategoriaResponse, Categoria> {
	
	@Override
	public Categoria requestToEntity(CategoriaRequest request) {
		if (request == null) {
			return null;
		}
		
		Categoria categoria = new Categoria();
		categoria.setNombre(request.nombre());
		categoria.setDescripcion(request.descripcion());
		return categoria;
	}
	
	@Override
	public CategoriaResponse entityToResponse(Categoria entity) {
		if (entity == null) {
			return null;
		}
		CategoriaResponse response = new CategoriaResponse(entity.getId(), entity.getNombre(), entity.getDescripcion());
		return response;
	}
}
