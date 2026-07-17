package com.app.hotelsystem.Service.Interfaces;

import com.app.hotelsystem.DTO.HuespedDTO.ActualizarHuespedDTO;
import com.app.hotelsystem.DTO.HuespedDTO.DetalleHuespedDTO;
import com.app.hotelsystem.DTO.HuespedDTO.CrearHuespedDTO;
import com.app.hotelsystem.Model.Huesped;

import java.util.List;
import java.util.Optional;

public interface HuespedService {
    List<DetalleHuespedDTO> listarTodos();
    Optional<DetalleHuespedDTO> BuscarPorId(Long id);
    DetalleHuespedDTO crear(CrearHuespedDTO crearHuespedDTO);
    DetalleHuespedDTO actualizar(Long id, ActualizarHuespedDTO actualizarHuespedDTO);
    void eliminar(Long id);
    List<DetalleHuespedDTO> buscarPorNombreOAprellido(String texto);
}
