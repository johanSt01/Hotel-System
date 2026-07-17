package com.app.hotelsystem.Service.Interfaces;

import com.app.hotelsystem.DTO.HabitacionDTO.CrearHabitacionDTO;
import com.app.hotelsystem.Model.Habitacion;

import java.util.List;
import java.util.Optional;

public interface HabitacionService {
    List<Habitacion> listarHabitaciones();
    Optional<Habitacion> buscarporId(Long id);
    List<Habitacion> listarPorHotel(Long hotelId);
    List<Habitacion> listarDisponiblesPorHotel(Long hotelId);
    Habitacion crear(CrearHabitacionDTO crearHabitacionDTO, Long hotelId);
    Habitacion actualizar(Long id, CrearHabitacionDTO crearHabitacionDTO);
    void eliminar(Long id);
    List<Habitacion> buscarPorPrecioMaximo(Double precioMaximo);
}
