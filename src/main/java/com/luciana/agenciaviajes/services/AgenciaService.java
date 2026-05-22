package com.luciana.agenciaviajes.services;

import com.luciana.agenciaviajes.models.Destino;
import com.luciana.agenciaviajes.models.Excursion;
import com.luciana.agenciaviajes.repositories.DestinoRepository;
import com.luciana.agenciaviajes.repositories.ExcursionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenciaService {

    private final DestinoRepository destinoRepo;
    private final ExcursionRepository excursionRepo;

    // DESTINOS
    public List<Destino> listarDestinos(String ciudad) {
        if (ciudad != null && !ciudad.isEmpty()) {
            return destinoRepo.findByCiudadContainingIgnoreCase(ciudad);
        }
        return destinoRepo.findAll();
    }

    public Destino guardarDestino(Destino d) { return destinoRepo.save(d); }
    public Destino buscarDestino(Long id) { return destinoRepo.findById(id).orElseThrow(); }
    public void borrarDestino(Long id) { destinoRepo.deleteById(id); }

    // EXCURSIONES
    public List<Excursion> listarExcursiones(Long destinoId) {
        if (destinoId == null) return excursionRepo.findAll();
        return excursionRepo.findByDestinoId(destinoId);
    }

    public List<Excursion> filtrarPorPrecio(double min, double max) {
        return excursionRepo.findByPrecioEurosBetween(min, max);
    }

    public List<Excursion> filtrarPorDuracion(int min, int max) {
        return excursionRepo.findByDuracionDiasBetween(min, max);
    }

    public List<Excursion> filtrarPorFechas(LocalDate desde, LocalDate hasta) {
        return excursionRepo.findByFechaSalidaBetween(desde, hasta);
    }

    public Double precioMedio(Long destinoId) {
        return excursionRepo.calcularPrecioMedio(destinoId);
    }

    public Excursion guardarExcursion(Excursion e) { return excursionRepo.save(e); }
    public Excursion buscarExcursion(Long id) { return excursionRepo.findById(id).orElseThrow(); }
    public void borrarExcursion(Long id) { excursionRepo.deleteById(id); }
}