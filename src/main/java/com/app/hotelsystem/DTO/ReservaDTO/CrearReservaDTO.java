package com.app.hotelsystem.DTO.ReservaDTO;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CrearReservaDTO(
        @NotNull(message = "Ingresar fecha de ingreso")
        LocalDate fechaIngreso,

        @NotNull(message = "Ingresar fecha de salida")
        @Future
        LocalDate fechaSalida,

        @NotNull
        Long huespedId,

        @NotNull
        Long habitacionId
) {
}
