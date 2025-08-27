package com.andres.proveedores.mappers;

import org.springframework.stereotype.Component;

import com.andres.commons.dto.ProveedorRequest;
import com.andres.commons.dto.ProveedorResponse;
import com.andres.commons.mappers.CommonMapper;
import com.andres.proveedores.entities.Proveedor;

@Component
public class ProveedorMapper extends CommonMapper<ProveedorRequest, ProveedorResponse, Proveedor>{
	
	@Override
	public Proveedor requestToEntity(ProveedorRequest request) {
		if (request == null) {
			return null;
		}
		
		Proveedor proveedor = new Proveedor();
		proveedor.setNombre(request.nombre());
		proveedor.setDireccion(request.direccion());
		return proveedor;
	}
	
	@Override
	public ProveedorResponse entityToResponse(Proveedor entity) {
		if (entity == null) {
			return null;
		}
		ProveedorResponse response = new ProveedorResponse(entity.getId(), entity.getNombre(), entity.getDireccion());
		return response;
	}
}
