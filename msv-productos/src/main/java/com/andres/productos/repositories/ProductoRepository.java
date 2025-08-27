package com.andres.productos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.andres.productos.entities.Producto;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{
	
	
	boolean existsByCategoria (Long idCategoria);
	
	@Query(nativeQuery = true, value = "SELECT COUNT(*) FROM PRODUCTO_PROVEEDORES"
			+ " WHERE ID = :idProveedor")
	int existsByIdProveedor(@Param("idProveedor")Long idProveedor);
}
