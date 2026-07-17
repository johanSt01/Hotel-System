package com.app.hotelsystem.DTO.HotelDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CrearHotelDTO(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 200, message = "El nombre no puede exceder los 200 caracteres")
        String nombre,

        @NotBlank(message = "La ciudad es obligatoria")
        String ciudad,

        //@NotBlank(message = "La dirección es obligatoria")
        @Size(max = 100, message = "La dirección no puede exceder los 100 caracteres")
        String direccion,

        Integer categoria,
        String telefono
) {
}
