package com.inventarios.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventarios.models.Repuesto;
import com.inventarios.repository.RepuestoRepository;
import com.inventarios.service.RepuestoService;

@Service
public class RepuestoServiceImpl implements RepuestoService {

    @Autowired
    private RepuestoRepository repo;

    
    @Override
    public List<Repuesto> listarTodos() {
        return repo.findAll();
    }

    
    @Override
    public Repuesto guardar(Repuesto repuesto) {
        return repo.save(repuesto);
    }

    
    @Override
    public Repuesto buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    
    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

}
