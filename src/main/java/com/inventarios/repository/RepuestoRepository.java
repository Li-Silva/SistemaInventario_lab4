package com.inventarios.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventarios.models.Repuesto;

@Repository
public interface RepuestoRepository 
       extends JpaRepository<Repuesto, Integer> {

    
    // BUSCAR POR NOMBRE

    List<Repuesto> findByNombreContaining(String nombre);

    
    // BUSCAR POR MODELO

    List<Repuesto> findByModeloIdModelo(Integer idModelo);

}