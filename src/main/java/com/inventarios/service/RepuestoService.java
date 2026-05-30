package com.inventarios.service;

import java.util.List;

import com.inventarios.models.Repuesto;

public interface RepuestoService {

    // Listar todos los repuestos
    public List<Repuesto> listarTodos();

    // Guardar repuesto
    public Repuesto guardar(Repuesto repuesto);

    // Buscar por ID
    public Repuesto buscarPorId(Integer id);

    // Eliminar repuesto
    public void eliminar(Integer id);

}
