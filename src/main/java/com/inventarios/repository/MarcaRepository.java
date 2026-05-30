package com.inventarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventarios.models.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Integer>{

    boolean existsByNombreIgnoreCase(String nombre);

}
