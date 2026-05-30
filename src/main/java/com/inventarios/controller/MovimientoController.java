package com.inventarios.controller;

import com.inventarios.models.Movimiento;
import com.inventarios.service.MovimientoService;
import com.inventarios.service.RepuestoService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;
    private final RepuestoService repuestoService;

    public MovimientoController(MovimientoService movimientoService,
                                RepuestoService repuestoService) {

        this.movimientoService = movimientoService;
        this.repuestoService = repuestoService;
    }

    // =========================
    // LISTA GENERAL (ENTRADAS + SALIDAS)
    // =========================
    @GetMapping
    public String listarMovimientos(Model model) {

        model.addAttribute("listaMovimientos",
                movimientoService.listarTodos());

        return "movimientos/listMovimiento";
    }

    // =========================
    // LISTA ENTRADAS (opcional si aún la usas)
    // =========================
    @GetMapping("/entradas")
    public String mostrarEntradas(Model model) {
        model.addAttribute("listaEntradas",
                movimientoService.obtenerEntradas());
        return "movimientos/entradas";
    }

    // =========================
    // LISTA SALIDAS (opcional si aún la usas)
    // =========================
    @GetMapping("/salidas")
    public String mostrarSalidas(Model model) {
        model.addAttribute("listaSalidas",
                movimientoService.obtenerSalidas());
        return "movimientos/salidas";
    }

    // =========================
    // FORM ENTRADAS
    // =========================
    @GetMapping("/formentradas")
    public String mostrarFormEntradas(Model model) {

        Movimiento movimiento = new Movimiento();
        movimiento.setTipo("entrada");

        model.addAttribute("movimiento", movimiento);

        model.addAttribute("listaRepuestos",
                repuestoService.listarTodos());

        return "movimientos/formentradas";
    }

    // =========================
    // FORM SALIDAS
    // =========================
    @GetMapping("/formsalidas")
    public String mostrarFormSalidas(Model model) {

        Movimiento movimiento = new Movimiento();
        movimiento.setTipo("salida");

        model.addAttribute("movimiento", movimiento);

        model.addAttribute("listaRepuestos",
                repuestoService.listarTodos());

        return "movimientos/formsalidas";
    }

    // =========================
    // GUARDAR MOVIMIENTO (CORREGIDO)
    // =========================
    @PostMapping("/guardar")
    public String guardarMovimiento(@ModelAttribute Movimiento movimiento) {

        movimientoService.guardarMovimiento(movimiento);

        // 👉 SIEMPRE IR A LISTA GENERAL
        return "redirect:/movimientos";
    }
}

