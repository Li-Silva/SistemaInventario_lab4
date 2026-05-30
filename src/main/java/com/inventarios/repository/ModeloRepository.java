package com.inventarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventarios.models.ModeloTelefono;

@Repository
public interface ModeloRepository extends JpaRepository<ModeloTelefono, Integer> {

}
