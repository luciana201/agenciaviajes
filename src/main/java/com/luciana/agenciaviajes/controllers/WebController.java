package com.luciana.agenciaviajes.controllers;

import com.luciana.agenciaviajes.models.Destino;
import com.luciana.agenciaviajes.models.Excursion;
import com.luciana.agenciaviajes.services.AgenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web")
@RequiredArgsConstructor
public class WebController {

    private final AgenciaService service;

    // DESTINOS
    @GetMapping("/destinos")
    public String listarDestinos(@RequestParam(required = false) String ciudad, Model model) {
        model.addAttribute("destinos", service.listarDestinos(ciudad));
        return "destinos/lista";
    }

    @GetMapping("/destinos/nueva")
    public String formNuevoDestino(Model model) {
        model.addAttribute("destino", new Destino());
        return "destinos/nueva";
    }

    @PostMapping("/destinos/nueva")
    public String guardarDestino(Destino d) {
        service.guardarDestino(d);
        return "redirect:/web/destinos";
    }

    @GetMapping("/destinos/editar/{id}")
    public String formEditarDestino(@PathVariable Long id, Model model) {
        model.addAttribute("destino", service.buscarDestino(id));
        return "destinos/editar";
    }

    @PostMapping("/destinos/editar/{id}")
    public String actualizarDestino(@PathVariable Long id, Destino d) {
        Destino existente = service.buscarDestino(id);
        existente.setPais(d.getPais());
        existente.setCiudad(d.getCiudad());
        existente.setContinente(d.getContinente());
        existente.setIdioma(d.getIdioma());
        service.guardarDestino(existente);
        return "redirect:/web/destinos";
    }

    @PostMapping("/destinos/borrar/{id}")
    public String borrarDestino(@PathVariable Long id) {
        service.borrarDestino(id);
        return "redirect:/web/destinos";
    }

    @GetMapping("/destinos/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        model.addAttribute("destino", service.buscarDestino(id));
        model.addAttribute("excursiones", service.listarExcursiones(id));
        model.addAttribute("precioMedio", service.precioMedio(id));
        return "destinos/detalle";
    }

    // EXCURSIONES
    @GetMapping("/excursiones")
    public String listarExcursiones(Model model) {
        model.addAttribute("excursiones", service.listarExcursiones(null));
        return "excursiones/lista";
    }

    @GetMapping("/excursiones/nueva")
    public String formNuevaExcursion(Model model) {
        model.addAttribute("excursion", new Excursion());
        model.addAttribute("destinos", service.listarDestinos(null));
        return "excursiones/nueva";
    }

    @PostMapping("/excursiones/nueva")
    public String guardarExcursion(Excursion e) {
        service.guardarExcursion(e);
        return "redirect:/web/excursiones";
    }

    @GetMapping("/excursiones/editar/{id}")
    public String formEditarExcursion(@PathVariable Long id, Model model) {
        model.addAttribute("excursion", service.buscarExcursion(id));
        model.addAttribute("destinos", service.listarDestinos(null));
        return "excursiones/editar";
    }

    @PostMapping("/excursiones/editar/{id}")
    public String actualizarExcursion(@PathVariable Long id, Excursion e) {
        Excursion existente = service.buscarExcursion(id);
        existente.setNombre(e.getNombre());
        existente.setDuracionDias(e.getDuracionDias());
        existente.setPrecioEuros(e.getPrecioEuros());
        existente.setFechaSalida(e.getFechaSalida());
        existente.setPlazas(e.getPlazas());
        service.guardarExcursion(existente);
        return "redirect:/web/excursiones";
    }

    @PostMapping("/excursiones/borrar/{id}")
    public String borrarExcursion(@PathVariable Long id) {
        service.borrarExcursion(id);
        return "redirect:/web/excursiones";
    }
}