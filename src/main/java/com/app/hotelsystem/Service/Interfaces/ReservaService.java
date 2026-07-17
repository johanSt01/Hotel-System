package com.app.hotelsystem.Service.Interfaces;

import com.app.hotelsystem.DTO.ReservaDTO.ActualizarReservaDTO;
import com.app.hotelsystem.DTO.ReservaDTO.CrearReservaDTO;
import com.app.hotelsystem.DTO.ReservaDTO.DetalleReservaDTO;
import com.app.hotelsystem.Model.Reserva;

import java.util.List;
import java.util.Optional;

public interface ReservaService {
    List<DetalleReservaDTO> listarTodas();
    Optional<DetalleReservaDTO> buscarPorId(Long id);
    DetalleReservaDTO crear(CrearReservaDTO crearReservaDTO); //Se debe verificar disponibilidad
    DetalleReservaDTO actualizar(Long id, ActualizarReservaDTO actualizarReservaDTO);
    void cancelar(Long id); //Cambiar el estado a CANCELADA
    List<DetalleReservaDTO> listarPorHuesped(Long huespedId);
    DetalleReservaDTO agregarServicio(Long reservaId, Long servicioId); //Agregar un servicio a una reserva existente
}
