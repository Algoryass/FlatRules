package com.flatrules.controller;

import com.flatrules.model.Norma;
import com.flatrules.model.Piso;
import com.flatrules.service.NormaService;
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
public class NormaController {

    private final NormaService normaService;
    private final PisoService pisoService;

    public NormaController(NormaService normaService, PisoService pisoService) {
        this.normaService = normaService;
        this.pisoService = pisoService;
    }

    // Formulario para proponer una norma en un piso
    @GetMapping("/pisos/{idPiso}/normas/nueva")
    public String nueva(@PathVariable Integer idPiso, Model model) {
        Piso piso = pisoService.buscarPorId(idPiso);
        if (piso == null) {
            return "redirect:/pisos";
        }
        Norma norma = new Norma();
        norma.setEstado(NormaService.PROPUESTA);
        model.addAttribute("piso", piso);
        model.addAttribute("norma", norma);
        return "normas/formulario";
    }

    @PostMapping("/pisos/{idPiso}/normas/guardar")
    public String guardar(@PathVariable Integer idPiso,
                          @Valid @ModelAttribute("norma") Norma norma,
                          BindingResult resultado,
                          Model model) {
        Piso piso = pisoService.buscarPorId(idPiso);
        if (piso == null) {
            return "redirect:/pisos";
        }
        if (resultado.hasErrors()) {
            model.addAttribute("piso", piso);
            return "normas/formulario";
        }
        norma.setPiso(piso); // RN3: la norma siempre pertenece a un piso
        normaService.guardar(norma);
        return "redirect:/pisos/" + idPiso;
    }

    @PostMapping("/normas/{id}/aceptar")
    public String aceptar(@PathVariable Integer id) {
        Norma norma = normaService.buscarPorId(id);
        if (norma == null) {
            return "redirect:/pisos";
        }
        normaService.aceptar(norma);
        return "redirect:/pisos/" + norma.getPiso().getId();
    }

    @PostMapping("/normas/{id}/eliminar")
    public String eliminar(@PathVariable Integer id) {
        Norma norma = normaService.buscarPorId(id);
        if (norma == null) {
            return "redirect:/pisos";
        }
        Integer idPiso = norma.getPiso().getId();
        normaService.eliminar(norma);
        return "redirect:/pisos/" + idPiso;
    }
}
