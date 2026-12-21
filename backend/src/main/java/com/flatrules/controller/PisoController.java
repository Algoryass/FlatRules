package com.flatrules.controller;

import com.flatrules.model.Piso;
import com.flatrules.service.NormaService;
import com.flatrules.service.PisoDetalleService;
import com.flatrules.service.PisoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PisoController {

    private final PisoService pisoService;
    private final PisoDetalleService pisoDetalleService;
    private final NormaService normaService;

    public PisoController(PisoService pisoService,
                          PisoDetalleService pisoDetalleService,
                          NormaService normaService) {
        this.pisoService = pisoService;
        this.pisoDetalleService = pisoDetalleService;
        this.normaService = normaService;
    }

    // Lista de pisos
    @GetMapping("/pisos")
    public String lista(Model model) {
        model.addAttribute("pisos", pisoService.listar());
        return "pisos/lista";
    }

    // Formulario vacío para crear un piso
    @GetMapping("/pisos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("piso", new Piso());
        return "pisos/formulario";
    }

    // Formulario con los datos de un piso para editarlo
    @GetMapping("/pisos/{id}/editar")
    public String editar(@PathVariable Integer id, Model model) {
        Piso piso = pisoService.buscarPorId(id);
        if (piso == null) {
            return "redirect:/pisos";
        }
        model.addAttribute("piso", piso);
        return "pisos/formulario";
    }

    // Guardar (crear o actualizar) con validación
    @PostMapping("/pisos/guardar")
    public String guardar(@Valid @ModelAttribute("piso") Piso piso,
                          BindingResult resultado) {

        if (!pisoService.codigoDisponible(piso)) {
            resultado.rejectValue("codigoInvitacion", "duplicado",
                    "Ese código de invitación ya lo usa otro piso");
        }

        if (resultado.hasErrors()) {
            return "pisos/formulario"; // se mantienen los datos y se muestran los errores
        }

        Piso guardado = pisoService.guardar(piso);
        return "redirect:/pisos/" + guardado.getId();
    }

    // Detalle de un piso con todos sus datos
    @GetMapping("/pisos/{id}")
    public String detalle(@PathVariable Integer id, Model model) {
        Piso piso = pisoService.buscarPorId(id);
        if (piso == null) {
            return "redirect:/pisos";
        }
        model.addAttribute("piso", piso);
        model.addAttribute("usuarios", pisoDetalleService.usuarios(piso));
        model.addAttribute("normas", normaService.listarPorPiso(piso));
        model.addAttribute("tareas", pisoDetalleService.tareas(piso));
        model.addAttribute("gastos", pisoDetalleService.gastos(piso));
        model.addAttribute("totalGastos", pisoDetalleService.totalGastos(piso));
        model.addAttribute("reparto", pisoDetalleService.repartoPorPersona(piso));
        model.addAttribute("votaciones", pisoDetalleService.votaciones(piso));
        return "pisos/detalle";
    }
}
