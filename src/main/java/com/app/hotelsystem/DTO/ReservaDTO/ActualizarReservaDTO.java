package com.app.hotelsystem.DTO.ReservaDTO;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ActualizarReservaDTO(
        @NotNull
        LocalDate fechaIngreso,

        @NotNull
        LocalDate fechaSalida,

        @NotNull
        Long habitacionId
) {
}
