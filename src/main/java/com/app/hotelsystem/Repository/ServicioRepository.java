package com.app.hotelsystem.Repository;

import com.app.hotelsystem.Model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicioRepository extends JpaRepository<Servicio,Long> {
    List<Servicio> findByDisponible(Boolean disponible);
    List<Servicio> findByNombreContainingIgnoreCase(String nombre);
}
