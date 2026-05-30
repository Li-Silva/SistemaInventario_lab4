package com.inventarios.serviceImpl;

import com.inventarios.models.Movimiento;
import com.inventarios.repository.MovimientoRepository;
import com.inventarios.service.MovimientoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository repo;

    public MovimientoServiceImpl(MovimientoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Movimiento> obtenerEntradas() {
        return repo.findByTipoIgnoreCase("entrada");
    }

    @Override
    public List<Movimiento> obtenerSalidas() {
        return repo.findByTipoIgnoreCase("salida");
    }

    @Override
    public Movimiento guardarMovimiento(Movimiento movimiento) {
        return repo.save(movimiento);
    }

    @Override
    public List<Movimiento> listarTodos() {
        return repo.findAll();
    }
}

