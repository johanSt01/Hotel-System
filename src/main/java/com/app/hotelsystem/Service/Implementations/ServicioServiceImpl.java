package com.app.hotelsystem.Service.Implementations;

import com.app.hotelsystem.DTO.ReservaDTO.DetalleReservaDTO;
import com.app.hotelsystem.DTO.ServicioDTO.DetalleServicioDTO;
import com.app.hotelsystem.DTO.ServicioDTO.ServicioDTO;
import com.app.hotelsystem.Service.Interfaces.ServicioService;

import java.util.List;
import java.util.Optional;

public class ServicioServiceImpl implements ServicioService {
    @Override
    public List<DetalleServicioDTO> listarTodos() {
        return List.of();
    }

    @Override
    public List<DetalleServicioDTO> listarDisponibles() {
        return List.of();
    }

    @Override
    public Optional<DetalleServicioDTO> buscarSPorId(Long id) {
        return Optional.empty();
    }

    @Override
    public DetalleReservaDTO crear(ServicioDTO servicioDTO) {
        return null;
    }

    @Override
    public DetalleReservaDTO actualizar(Long id, ServicioDTO servicioDTO) {
        return null;
    }

    @Override
    public void eliminar(Long id) {

    }
}
