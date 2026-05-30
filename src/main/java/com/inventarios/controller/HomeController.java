package com.inventarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.inventarios.repository.MarcaRepository;
import com.inventarios.repository.MovimientoRepository;
import com.inventarios.repository.RepuestoRepository;

@Controller
public class HomeController {

    @Autowired
    private MarcaRepository marcaRepo;

    @Autowired
    private RepuestoRepository repuestoRepo;

    @Autowired
    private MovimientoRepository movimientoRepo;


    // DASHBOARD

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        // TOTAL MARCAS
        model.addAttribute("totalMarcas",
                marcaRepo.count());

        // TOTAL REPUESTOS
        model.addAttribute("totalRepuestos",
                repuestoRepo.count());

        // LISTA MOVIMIENTOS
        model.addAttribute("listaMovimientos",
                movimientoRepo.findAll());

        return "home/dashboard";
    }

}