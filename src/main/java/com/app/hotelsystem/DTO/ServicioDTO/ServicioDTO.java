package com.app.hotelsystem.DTO.ServicioDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ServicioDTO(
        @NotBlank
        String nombre,

        String descripcion,

        @NotNull
        @Positive
        Double precio,

        boolean disponible
) {
}
