package com.andres.productos.mappers;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.andres.commons.dto.CategoriaResponse;
import com.andres.commons.dto.ProductoRequest;
import com.andres.commons.dto.ProductoResponse;
import com.andres.commons.dto.ProveedorResponse;
import com.andres.commons.mappers.CommonMapper;
import com.andres.productos.clients.CategoriaClient;
import com.andres.productos.clients.ProveedorClient;
import com.andres.productos.entities.Producto;
import com.andres.productos.entities.Proveedor;

@Component	
public class ProductoMapper extends CommonMapper<ProductoRequest, ProductoResponse, Producto>{
	
	private CategoriaClient categoriaClient;
	
	private ProveedorClient proveedorClient;
	
	

	public ProductoMapper(CategoriaClient categoriaClient, ProveedorClient proveedorClient) {
		this.categoriaClient = categoriaClient;
		this.proveedorClient = proveedorClient;
	}

	//Inyectar repositorio categoria
	@Override
	public Producto requestToEntity(ProductoRequest request) {
		if (request == null) {
			return null;
		}
		
		Producto producto = new Producto();
		producto.setNombre(request.nombre());
		producto.setDescripcion(request.descripcion());
		producto.setPrecio(request.precio());
		producto.setStock(request.stock());
		producto.setCategoria(request.idCategoria());
		Set<Proveedor> proveedores = new HashSet<>();
		
		request.idProveedores().forEach(id -> {
			Proveedor proveedor = this.proveedorResponseToProveedor(proveedorClient.getProvedorById(id));
			proveedores.add(proveedor);
		});
		
		producto.setProveedores(proveedores);
		return producto;
	}
	
	@Override
	public ProductoResponse entityToResponse(Producto entity) {
		if (entity == null) {
			return null;
		}
		
		CategoriaResponse categoria = categoriaClient.getCategoriaById(entity.getCategoria());
		Set<String> proveedores = entity.getProveedores().stream().map(Proveedor::getNombre)
				.collect(Collectors.toSet());
		
		ProductoResponse response = new ProductoResponse(
				entity.getId(), 
				entity.getNombre(), 
				entity.getDescripcion(),
				entity.getPrecio(), 
				entity.getStock(),
				categoria.nombre(),
				proveedores
				);
		return response;
	}
	
	private Proveedor proveedorResponseToProveedor(ProveedorResponse response) {
		if(response == null) {
			return null;
		}
		
		Proveedor proveedor = new Proveedor();
		proveedor.setId(response.id());
		proveedor.setNombre(response.nombre());
		proveedor.setDireccion(response.direccion());
		return proveedor;
	}
}
