package com.app.hotelsystem.Service.Implementations;

import com.app.hotelsystem.DTO.ReservaDTO.ActualizarReservaDTO;
import com.app.hotelsystem.DTO.ReservaDTO.CrearReservaDTO;
import com.app.hotelsystem.DTO.ReservaDTO.DetalleReservaDTO;
import com.app.hotelsystem.Service.Interfaces.ReservaService;

import java.util.List;
import java.util.Optional;

public class ReservaServiceImpl implements ReservaService {
    @Override
    public List<DetalleReservaDTO> listarTodas() {
        return List.of();
    }

    @Override
    public Optional<DetalleReservaDTO> buscarPorId(Long id) {
        return Optional.empty();
    }

    @Override
    public DetalleReservaDTO crear(CrearReservaDTO crearReservaDTO) {
        return null;
    }

    @Override
    public DetalleReservaDTO actualizar(Long id, ActualizarReservaDTO actualizarReservaDTO) {
        return null;
    }

    @Override
    public void cancelar(Long id) {

    }

    @Override
    public List<DetalleReservaDTO> listarPorHuesped(Long huespedId) {
        return List.of();
    }

    @Override
    public DetalleReservaDTO agregarServicio(Long reservaId, Long servicioId) {
        return null;
    }
}
