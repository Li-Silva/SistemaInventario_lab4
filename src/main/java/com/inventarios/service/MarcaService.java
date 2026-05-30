package com.inventarios.service;

import java.util.List;

import com.inventarios.models.Marca;

public interface MarcaService {

    // LISTAR
    public List<Marca> listarTodas();

    // GUARDAR
    public void guardar(Marca marca);

    // BUSCAR POR ID
    public Marca buscarPorId(Integer id);

    // ELIMINAR
    public void eliminar(Integer id);

}
