package com.andres.categorias.services;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.andres.categorias.clients.ProductoClient;
import com.andres.categorias.entities.Categoria;
import com.andres.categorias.mappers.CategoriaMapper;
import com.andres.categorias.repositories.CategoriasRepository;
import com.andres.commons.dto.CategoriaRequest;
import com.andres.commons.dto.CategoriaResponse;
import com.andres.commons.exceptions.EntidadRelacionadaExcepttion;
@Service
public class CategoriaServiceImpl implements CategoriaService {
	private final CategoriasRepository repositoy;
	
	private ProductoClient productoClient;
	
	private final CategoriaMapper mapper;
	

	public CategoriaServiceImpl(CategoriasRepository repositoy, ProductoClient productoClient, CategoriaMapper mapper) {
		this.repositoy = repositoy;
		this.productoClient = productoClient;
		this.mapper = mapper;
	}

	@Override
	@Transactional(readOnly = true)
	public List<CategoriaResponse> listar() {
		// TODO Auto-generated method stub
		return repositoy.findAll().stream().map(mapper::entityToResponse).toList(); 
	}

	@Override
	@Transactional(readOnly = true)
	public CategoriaResponse obtenerPorId(Long id) {
		return mapper.entityToResponse(repositoy.findById(id).orElseThrow()); 
	}

	@Override
	@Transactional
	public CategoriaResponse insertar(CategoriaRequest request) {
		return mapper.entityToResponse(repositoy.save(mapper.requestToEntity(request))); 
	}

	@Override
	public CategoriaResponse actulizar(CategoriaRequest request, Long id) {
		Categoria categoria = repositoy.findById(id).orElseThrow();
		categoria.setNombre(request.nombre());
		categoria.setDescripcion(request.descripcion());
		return mapper.entityToResponse(repositoy.save(categoria));
	}
 
	@Override
	public CategoriaResponse eliminar(Long id) {
		Categoria categoria = repositoy.findById(id).orElseThrow();
		boolean isPresent = productoClient.categoriasIsPresents(id);
		if (isPresent) {
			throw new EntidadRelacionadaExcepttion("El proveedor esta refenciado a un producto y no se puede eliminar");
		}
		repositoy.deleteById(id);
		return mapper.entityToResponse(categoria);
	}
	
	
}
