package com.andres.proveedores.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.andres.commons.dto.ProveedorRequest;
import com.andres.commons.dto.ProveedorResponse;
import com.andres.commons.exceptions.EntidadRelacionadaExcepttion;
import com.andres.proveedores.client.ProductoClient;
import com.andres.proveedores.entities.Proveedor;
import com.andres.proveedores.mappers.ProveedorMapper;
import com.andres.proveedores.repositories.ProveedorRepository;


@Service
public class ProveedorServiceImpl implements ProveedorService {

	private final ProveedorRepository repository;
	
	private final ProveedorMapper mapper;
	
	private final ProductoClient productoClient;

	

	public ProveedorServiceImpl(ProveedorRepository repository, ProveedorMapper mapper, ProductoClient productoClient) {
		super();
		this.repository = repository;
		this.mapper = mapper;
		this.productoClient = productoClient;
	}

	@Override
	public List<ProveedorResponse> listar() {
		// TODO Auto-generated method stub
		return repository.findAll().stream().map(mapper::entityToResponse).toList(); 
	}

	@Override
	public ProveedorResponse insertar(ProveedorRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request))); 
	}

	@Override
	public ProveedorResponse actulizar(ProveedorRequest request, Long id) {
		Proveedor proveedor = repository.findById(id).orElseThrow();
		proveedor.setNombre(request.nombre());
		proveedor.setDireccion(request.direccion());
		return mapper.entityToResponse(repository.save(proveedor));
	}

	@Override
	public ProveedorResponse eliminar(Long id) {
		Proveedor proveedor = repository.findById(id).orElseThrow();
		boolean isPresent = productoClient.proveedorIsPresent(id);
		if (isPresent) {
			throw new EntidadRelacionadaExcepttion("El proveedor esta refenciado a un producto y no se puede eliminar");
		}
		repository.deleteById(id);
		return mapper.entityToResponse(proveedor);
	}

	@Override
	public ProveedorResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow()); 
	}
	
	
}
