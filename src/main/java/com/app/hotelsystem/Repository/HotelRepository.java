package com.app.hotelsystem.Repository;

import com.app.hotelsystem.Model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByCiudad(String ciudad);
    List<Hotel> findByNombreContainingIgnoreCase(String nombre);

    // Hoteles que tienen al menos una habitación disponible
    @Query("SELECT DISTINCT h FROM Hotel h JOIN h.habitaciones d WHERE d.disponible = :disponible")
    List<Hotel> buscarPorDisponibilidad(@Param("disponible") boolean disponible);
}
