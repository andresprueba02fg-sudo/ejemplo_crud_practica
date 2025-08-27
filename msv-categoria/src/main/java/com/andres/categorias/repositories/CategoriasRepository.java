package com.andres.categorias.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.andres.categorias.entities.Categoria;


@Repository
public interface CategoriasRepository extends JpaRepository<Categoria, Long>{

}
