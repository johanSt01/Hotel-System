package com.app.hotelsystem.Repository;

import com.app.hotelsystem.Model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByHuespedId(Long huesped_id);

    List<Reserva> findByEstado(String estado);

    @Query("SELECT r FROM Reserva r WHERE r.fechaIngreso BETWEEN :fechaInicio AND :fechaFin")
    List<Reserva> findByRangoFechas (@Param("fechaInicio") LocalDate fechaInicio, @Param("fechaFin") LocalDate fechaFin);

    @Query("SELECT r FROM Reserva r WHERE r.estado IN ('CONFIRMADA', 'PENDIENTE') AND r.habitacion.id = :habitacionId")
    List<Reserva> findByEstadoAndhabitacionId(@Param("habitacionId") Long habitacionId);
}
