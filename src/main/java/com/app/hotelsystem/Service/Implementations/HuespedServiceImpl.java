package com.app.hotelsystem.Service.Implementations;

import com.app.hotelsystem.DTO.HuespedDTO.ActualizarHuespedDTO;
import com.app.hotelsystem.DTO.HuespedDTO.CrearHuespedDTO;
import com.app.hotelsystem.DTO.HuespedDTO.DetalleHuespedDTO;
import com.app.hotelsystem.Model.Huesped;
import com.app.hotelsystem.Service.Interfaces.HuespedService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HuespedServiceImpl implements HuespedService {

    @Override
    public List<DetalleHuespedDTO> listarTodos() {
        return List.of();
    }

    @Override
    public Optional<DetalleHuespedDTO> BuscarPorId(Long id) {
        return Optional.empty();
    }

    @Override
    public DetalleHuespedDTO crear(CrearHuespedDTO crearHuespedDTO) {
        return null;
    }

    @Override
    public DetalleHuespedDTO actualizar(Long id, ActualizarHuespedDTO actualizarHuespedDTO) {
        return null;
    }

    @Override
    public void eliminar(Long id) {

    }

    @Override
    public List<DetalleHuespedDTO> buscarPorNombreOAprellido(String texto) {
        return List.of();
    }
}
