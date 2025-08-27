package com.andres.productos.entities;

import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRODUCTOS")
public class Producto {
	
	@Id
	@GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "PRODUCTOS_SEQ")
	@SequenceGenerator(name = "PRODUCTOS_SEQ", sequenceName = "PRODUCTOS_SEQ", allocationSize = 1)//Auto incrementable de 1 en 1
	@Column(name = "ID_PRODUCTO")
	private Long id; 
	
	@Column(name = "NOMBRE", nullable = false, length = 30)
	private String nombre;
	
	@Column(name = "DESCRIPCION", nullable = false, length = 50)
	private String descripcion;
	
	@Column(name = "PRECIO", nullable = false)
	private Double precio;
	
	@Column(name = "STOCK", nullable = false)
	private Integer stock;

	@Column(name = "ID_CATEGORIA", nullable = false)
	private Long categoria;
	
	@ElementCollection
	@CollectionTable(name = "PRODUCTO_PROVEEDORES", joinColumns = @JoinColumn(name = "ID_PRODUCTO"))
	private Set<Proveedor> proveedores;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public Long getCategoria() {
		return categoria;
	}

	public void setCategoria(Long categoria) {
		this.categoria = categoria;
	}

	public Set<Proveedor> getProveedores() {
		return proveedores;
	}

	public void setProveedores(Set<Proveedor> proveedores) {
		this.proveedores = proveedores;
	}
	
}
