package com.app.hotelsystem.Service.Implementations;

import com.app.hotelsystem.DTO.HotelDTO.CrearHotelDTO;
import com.app.hotelsystem.Model.Hotel;
import com.app.hotelsystem.Service.Interfaces.HotelService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelServiceImpl implements HotelService {
    @Override
    public List<Hotel> listarTodos() {
        return List.of();
    }

    @Override
    public Optional<Hotel> buscarPorId(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Hotel> buscarPorCiudad(String ciudad) {
        return List.of();
    }

    @Override
    public Hotel crearHotel(CrearHotelDTO hoteldto) {
        return null;
    }

    @Override
    public Hotel actualizarHotel(Long id, CrearHotelDTO hoteldto) {
        return null;
    }

    @Override
    public void eliminarHotel(Long id) {

    }

    @Override
    public List<Hotel> bucarConHabitacionesDisponibles() {
        return List.of();
    }
}
