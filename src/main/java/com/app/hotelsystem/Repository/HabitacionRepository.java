package com.app.hotelsystem.Repository;

import com.app.hotelsystem.Model.Enum.TipoHabitacion;
import com.app.hotelsystem.Model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {
    List<Habitacion> findByHotelId(Long hotelId);
    List<Habitacion> findByDisponibleAndHotelId(Boolean disponible, Long hotelId);
    List<Habitacion> findByTipo(TipoHabitacion tipo);

    @Query("SELECT h FROM Habitacion h WHERE h.precioNoche <= :precioDeseado")
    List<Habitacion> findByPrecioDeseado(@Param("precioDeseado") Double precioDeseado);
}
