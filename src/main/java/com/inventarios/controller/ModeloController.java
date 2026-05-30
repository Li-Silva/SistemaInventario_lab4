package com.inventarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.inventarios.models.ModeloTelefono;
import com.inventarios.service.ModeloService;
import com.inventarios.repository.MarcaRepository;

@Controller
public class ModeloController {

    @Autowired
    private ModeloService service;

    @Autowired
    private MarcaRepository marcaRepo;

    // lista modelos
    @GetMapping("/modelos")
    public String listar(Model model) {

        List<ModeloTelefono> lista = service.listarTodos();

        model.addAttribute("listModelo", lista);

        return "modelos/listModelo";
    }

    // nuevo modelo form
    @GetMapping("/modelos/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("modelo",
                new ModeloTelefono());

        model.addAttribute("listMarcas",
                marcaRepo.findAll());

        return "modelos/formModelo";
    }

    // guardar modelo
    @PostMapping("/modelos/guardar")
    public String guardar(@ModelAttribute ModeloTelefono modelo) {

        service.guardar(modelo);

        return "redirect:/modelos";
    }

    // editar modelo
    @GetMapping("/modelos/editar/{id}")
    public String editar(@PathVariable Integer id,
                         Model model) {

        ModeloTelefono modelo =
                service.buscarPorId(id);

        model.addAttribute("modelo", modelo);

        model.addAttribute("listMarcas",
                marcaRepo.findAll());

        return "modelos/formModelo";
    }

    // eliminar modelo
    @GetMapping("/modelos/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {

        service.eliminar(id);

        return "redirect:/modelos";
    }

}
