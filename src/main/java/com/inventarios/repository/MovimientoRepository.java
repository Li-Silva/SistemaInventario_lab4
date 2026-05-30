package com.inventarios.repository;

import com.inventarios.models.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    @Query("SELECT m FROM Movimiento m WHERE UPPER(m.tipo) = UPPER(:tipo)")
    List<Movimiento> findByTipoIgnoreCase(String tipo);
}



