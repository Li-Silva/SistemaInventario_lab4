package com.inventarios.repository;

import com.inventarios.models.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    List<Movimiento> findByTipoIgnoreCase(String tipo);
}



