package com.inventarios.service;

import com.inventarios.models.Movimiento;
import java.util.List;

public interface MovimientoService {

    // LISTAR TODOS
    List<Movimiento> listarTodos();

    // ENTRADAS
    List<Movimiento> obtenerEntradas();

    // SALIDAS
    List<Movimiento> obtenerSalidas();

    // GUARDAR
    Movimiento guardarMovimiento(Movimiento movimiento);
    


}



