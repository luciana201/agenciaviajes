package com.luciana.agenciaviajes.controllers;

import com.luciana.agenciaviajes.models.Destino;
import com.luciana.agenciaviajes.models.Excursion;
import com.luciana.agenciaviajes.services.AgenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final AgenciaService service;

    // DESTINOS
    @GetMapping("/destinos")
    public List<Destino> listarDestinos(@RequestParam(required = false) String ciudad) {
        return service.listarDestinos(ciudad);
    }

    @GetMapping("/destinos/{id}")
    public Destino obtenerDestino(@PathVariable Long id) {
        return service.buscarDestino(id);
    }

    @PostMapping("/destinos")
    public Destino crearDestino(@RequestBody Destino d) {
        return service.guardarDestino(d);
    }

    @PutMapping("/destinos/{id}")
    public Destino actualizarDestino(@PathVariable Long id, @RequestBody Destino d) {
        Destino existente = service.buscarDestino(id);
        existente.setPais(d.getPais());
        existente.setCiudad(d.getCiudad());
        existente.setContinente(d.getContinente());
        existente.setIdioma(d.getIdioma());
        return service.guardarDestino(existente);
    }

    @DeleteMapping("/destinos/{id}")
    public void borrarDestino(@PathVariable Long id) {
        service.borrarDestino(id);
    }

    // EXCURSIONES
    @GetMapping("/excursiones")
    public List<Excursion> listarExcursiones(@RequestParam(required = false) Long destinoId) {
        return service.listarExcursiones(destinoId);
    }

    @GetMapping("/excursiones/{id}")
    public Excursion obtenerExcursion(@PathVariable Long id) {
        return service.buscarExcursion(id);
    }

    @PostMapping("/excursiones")
    public Excursion crearExcursion(@RequestBody Excursion e) {
        return service.guardarExcursion(e);
    }

    @PutMapping("/excursiones/{id}")
    public Excursion actualizarExcursion(@PathVariable Long id, @RequestBody Excursion e) {
        Excursion existente = service.buscarExcursion(id);
        existente.setNombre(e.getNombre());
        existente.setDuracionDias(e.getDuracionDias());
        existente.setPrecioEuros(e.getPrecioEuros());
        existente.setFechaSalida(e.getFechaSalida());
        existente.setPlazas(e.getPlazas());
        return service.guardarExcursion(existente);
    }

    @DeleteMapping("/excursiones/{id}")
    public void borrarExcursion(@PathVariable Long id) {
        service.borrarExcursion(id);
    }
}