package com.luciana.agenciaviajes.repositories;

import com.luciana.agenciaviajes.models.Destino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DestinoRepository extends JpaRepository<Destino, Long> {

    List<Destino> findByCiudadContainingIgnoreCase(String ciudad);
}