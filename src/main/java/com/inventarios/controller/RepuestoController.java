package com.inventarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.inventarios.models.Repuesto;
import com.inventarios.repository.ModeloRepository;
import com.inventarios.service.RepuestoService;

@Controller
public class RepuestoController {

    @Autowired
    private RepuestoService repuestoService;

    @Autowired
    private ModeloRepository modeloRepo;

    
    // LISTAR REPUESTOS

    @GetMapping("/repuestos")
    public String listarRepuestos(Model model) {

        model.addAttribute("listaRepuestos",
                repuestoService.listarTodos());

        return "repuestos/listRepuestos";
    }

    
    // FORMULARIO NUEVO REPUESTO

    @GetMapping("/repuestos/nuevo")
    public String nuevoRepuesto(Model model) {

        model.addAttribute("repuesto",
                new Repuesto());

        model.addAttribute("listaModelos",
                modeloRepo.findAll());

        return "repuestos/fomRepuesto";
    }

    
    // GUARDAR REPUESTO

    @PostMapping("/repuestos/guardar")
    public String guardarRepuesto(
            @ModelAttribute Repuesto repuesto) {

        repuestoService.guardar(repuesto);

        return "redirect:/repuestos";
    }

    
    // EDITAR REPUESTO

    @GetMapping("/repuestos/editar/{id}")
    public String editarRepuesto(
            @PathVariable Integer id,
            Model model) {

        Repuesto repuesto =
                repuestoService.buscarPorId(id);

        model.addAttribute("repuesto",
                repuesto);

        model.addAttribute("listaModelos",
                modeloRepo.findAll());

        return "repuestos/fomRepuesto";
    }

    
    // ELIMINAR REPUESTO

    @GetMapping("/repuestos/eliminar/{id}")
    public String eliminarRepuesto(
            @PathVariable Integer id) {

        repuestoService.eliminar(id);

        return "redirect:/repuestos";
    }

}