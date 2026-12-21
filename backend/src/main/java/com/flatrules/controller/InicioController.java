package com.flatrules.controller;

import com.flatrules.service.EstadoBaseDatosService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    private final EstadoBaseDatosService estadoBaseDatosService;

    public InicioController(EstadoBaseDatosService estadoBaseDatosService) {
        this.estadoBaseDatosService = estadoBaseDatosService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("filas", estadoBaseDatosService.filasPorTabla());
        return "inicio";
    }
}
