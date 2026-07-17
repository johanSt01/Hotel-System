package com.app.hotelsystem.DTO.ServicioDTO;

public record DetalleServicioDTO(

        Long id,

        String nombre,

        String descripcion,

        Double precio,

        boolean disponible
) {
}
