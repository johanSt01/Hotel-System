package com.app.hotelsystem.Service.Implementations;

import com.app.hotelsystem.DTO.HabitacionDTO.CrearHabitacionDTO;
import com.app.hotelsystem.Model.Habitacion;
import com.app.hotelsystem.Service.Interfaces.HabitacionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HabitacionServiceImpl implements HabitacionService {
    @Override
    public List<Habitacion> listarHabitaciones() {
        return List.of();
    }

    @Override
    public Optional<Habitacion> buscarporId(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Habitacion> listarPorHotel(Long hotelId) {
        return List.of();
    }

    @Override
    public List<Habitacion> listarDisponiblesPorHotel(Long hotelId) {
        return List.of();
    }

    @Override
    public Habitacion crear(CrearHabitacionDTO crearHabitacionDTO, Long hotelId) {
        return null;
    }

    @Override
    public Habitacion actualizar(Long id, CrearHabitacionDTO crearHabitacionDTO) {
        return null;
    }

    @Override
    public void eliminar(Long id) {

    }

    @Override
    public List<Habitacion> buscarPorPrecioMaximo(Double precioMaximo) {
        return List.of();
    }
}
