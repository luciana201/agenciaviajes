package com.luciana.agenciaviajes.repositories;

import com.luciana.agenciaviajes.models.Excursion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExcursionRepository extends JpaRepository<Excursion, Long> {

    List<Excursion> findByDestinoId(Long destinoId);

    List<Excursion> findByPrecioEurosBetween(double min, double max);

    List<Excursion> findByDuracionDiasBetween(int min, int max);

    List<Excursion> findByFechaSalidaBetween(LocalDate desde, LocalDate hasta);

    @Query("SELECT AVG(e.precioEuros) FROM Excursion e WHERE e.destino.id = :destinoId")
    Double calcularPrecioMedio(@Param("destinoId") Long destinoId);
}