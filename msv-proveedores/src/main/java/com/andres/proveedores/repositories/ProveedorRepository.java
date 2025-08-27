package com.andres.proveedores.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.andres.proveedores.entities.Proveedor;



@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
	
}
