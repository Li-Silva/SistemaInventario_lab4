package com.inventarios.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventarios.models.ModeloTelefono;
import com.inventarios.repository.ModeloRepository;
import com.inventarios.service.ModeloService;

@Service
public class ModeloServiceImpl implements ModeloService {

    @Autowired
    private ModeloRepository repo;

    
    @Override
    public List<ModeloTelefono> listarTodos() {
        return repo.findAll();
    }

    
    @Override
    public ModeloTelefono guardar(ModeloTelefono modelo) {
        return repo.save(modelo);
    }

    
    @Override
    public ModeloTelefono buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    
    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

}
