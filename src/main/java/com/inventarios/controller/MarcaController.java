package com.inventarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.inventarios.models.Marca;
import com.inventarios.repository.MarcaRepository;

@Controller
public class MarcaController {

    @Autowired
    private MarcaRepository repo;

    // LISTAR
    @GetMapping("/marcas")
    public String listar(Model model) {

        model.addAttribute("marcas", repo.findAll());

        return "marcas/listMarca";
    }

    // NUEVA MARCA
    @GetMapping("/marcas/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("marca", new Marca());

        return "marcas/formMarca";
    }

    // GUARDAR
    @PostMapping("/marcas/guardar")
    public String guardar(@ModelAttribute Marca marca,
                           Model model) {

        // VALIDAR SI YA EXISTE LA MARCA
        if(repo.existsByNombreIgnoreCase(marca.getNombre())) {

            model.addAttribute("error",
                    "La marca ya existe");

            model.addAttribute("marca", marca);

            return "marcas/formMarca";
        }

        // FORMATO PRIMERA MAYUSCULA LO CUAL NO PERMITIRA INGRESAR UNA MARCA MAS VECES 
        String nombre = marca.getNombre();

        nombre = nombre.substring(0,1).toUpperCase() +
                 nombre.substring(1).toLowerCase();

        marca.setNombre(nombre);

        repo.save(marca);

        return "redirect:/marcas";
    }

    // EDITAR
    @GetMapping("/marcas/editar/{id}")
    public String editar(@PathVariable Integer id,
                         Model model) {

        Marca marca = repo.findById(id).get();

        model.addAttribute("marca", marca);

        return "marcas/formMarca";
    }

    // ELIMINAR
    @GetMapping("/marcas/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {

        repo.deleteById(id);

        return "redirect:/marcas";
    }

}
