package com.andres.productos.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.andres.commons.dto.ProductoRequest;
import com.andres.commons.dto.ProductoResponse;
import com.andres.commons.dto.ProveedorResponse;
import com.andres.productos.clients.CategoriaClient;
import com.andres.productos.clients.ProveedorClient;
import com.andres.productos.entities.Producto;
import com.andres.productos.entities.Proveedor;
import com.andres.productos.mappers.ProductoMapper;
import com.andres.productos.repositories.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService{
	private final ProductoRepository repositoy;
	private final ProductoMapper mapper;
	
	private ProveedorClient proveedorClient;

	public ProductoServiceImpl(ProductoRepository repositoy, ProductoMapper mapper, CategoriaClient categoriaClient,
			ProveedorClient proveedorClient) {
		this.repositoy = repositoy;
		this.mapper = mapper;
		this.proveedorClient = proveedorClient;
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProductoResponse> listar() {
		// TODO Auto-generated method stub
		return repositoy.findAll().stream().map(mapper::entityToResponse).toList(); 
	}

	@Override
	@Transactional(readOnly = true)
	public ProductoResponse obtenerPorId(Long id) {
		return mapper.entityToResponse(repositoy.findById(id).orElseThrow()); 
	}

	@Override
	@Transactional
	public ProductoResponse insertar(ProductoRequest request) {
		return mapper.entityToResponse(repositoy.save(mapper.requestToEntity(request))); 
	}

	@Override
	public ProductoResponse actulizar(ProductoRequest request, Long id) {
		Producto producto = repositoy.findById(id).orElseThrow();
		producto.setNombre(request.nombre());
		producto.setDescripcion(request.descripcion());
		producto.setPrecio(request.precio());
		producto.setStock(request.stock());
		producto.setCategoria(request.idCategoria());
		Set<Proveedor> proveedores = new HashSet<>();
		
		request.idProveedores().forEach(idProv -> {
			ProveedorResponse response = proveedorClient.getProvedorById(idProv);
			Proveedor proveedor = new Proveedor();
			proveedor.setId(response.id());
			proveedor.setNombre(response.nombre());
			proveedor.setDireccion(response.direccion());
			proveedores.add(proveedor);
		});
		
		producto.setProveedores(proveedores);
		return mapper.entityToResponse(repositoy.save(producto));
	}
 
	@Override
	@Transactional(readOnly = true)
	public ProductoResponse eliminar(Long id) {
		Producto producto = repositoy.findById(id).orElseThrow();
		repositoy.deleteById(id);
		return mapper.entityToResponse(producto);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean categoriaIsPresent(Long id) {
		// TODO Auto-generated method stub
		return repositoy.existsByCategoria(id);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean proveedorIsPresent(Long id) {
		// TODO Auto-generated method stub
		return repositoy.existsByIdProveedor(id) > 0;
	}
}
