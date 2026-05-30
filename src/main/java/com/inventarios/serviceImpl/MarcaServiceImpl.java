package com.inventarios.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventarios.models.Marca;
import com.inventarios.repository.MarcaRepository;
import com.inventarios.service.MarcaService;

@Service
public class MarcaServiceImpl implements MarcaService {

    @Autowired
    private MarcaRepository repo;

    // LISTAR
    @Override
    public List<Marca> listarTodas() {

        return repo.findAll();
    }

    // GUARDAR
    @Override
    public void guardar(Marca marca) {

        repo.save(marca);
    }

    // BUSCAR POR ID
    @Override
    public Marca buscarPorId(Integer id) {

        return repo.findById(id).orElse(null);
    }

    // ELIMINAR
    @Override
    public void eliminar(Integer id) {

        repo.deleteById(id);
    }

}
