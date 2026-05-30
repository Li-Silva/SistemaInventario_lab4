package com.inventarios.service;

import java.util.List;

import com.inventarios.models.ModeloTelefono;

public interface ModeloService {

    // Listar todos los modelos
    public List<ModeloTelefono> listarTodos();

    // Guardar modelo
    public ModeloTelefono guardar(ModeloTelefono modelo);

    // Buscar por ID
    public ModeloTelefono buscarPorId(Integer id);

    // Eliminar modelo
    public void eliminar(Integer id);

}