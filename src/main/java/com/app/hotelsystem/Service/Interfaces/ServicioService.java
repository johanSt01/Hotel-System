package com.app.hotelsystem.Service.Interfaces;

import com.app.hotelsystem.DTO.ReservaDTO.DetalleReservaDTO;
import com.app.hotelsystem.DTO.ServicioDTO.DetalleServicioDTO;
import com.app.hotelsystem.DTO.ServicioDTO.ServicioDTO;

import java.util.List;
import java.util.Optional;

public interface ServicioService {
    List<DetalleServicioDTO> listarTodos();
    List<DetalleServicioDTO> listarDisponibles();
    Optional<DetalleServicioDTO> buscarSPorId(Long id);
    DetalleReservaDTO crear(ServicioDTO servicioDTO);
    DetalleReservaDTO actualizar(Long id, ServicioDTO servicioDTO);
    void eliminar(Long id);
}
