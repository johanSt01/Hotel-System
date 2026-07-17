package com.app.hotelsystem.Service.Interfaces;

import com.app.hotelsystem.DTO.HotelDTO.CrearHotelDTO;
import com.app.hotelsystem.Model.Hotel;

import java.util.List;
import java.util.Optional;

public interface HotelService {
    List<Hotel> listarTodos();
    Optional<Hotel> buscarPorId(Long id);
    List<Hotel> buscarPorCiudad(String ciudad);
    Hotel crearHotel(CrearHotelDTO hoteldto);
    Hotel actualizarHotel(Long id, CrearHotelDTO hoteldto);
    void eliminarHotel(Long id);
    List<Hotel> bucarConHabitacionesDisponibles();
}
