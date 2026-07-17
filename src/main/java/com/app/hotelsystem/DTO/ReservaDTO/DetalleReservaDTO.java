package com.app.hotelsystem.DTO.ReservaDTO;

import com.app.hotelsystem.DTO.HabitacionDTO.ResumenHabitacionDTO;
import com.app.hotelsystem.DTO.HuespedDTO.ResumenHuespedDTO;
import com.app.hotelsystem.DTO.ServicioDTO.ResumenServicioDTO;
import com.app.hotelsystem.Model.Enum.EstadoReserva;

import java.time.LocalDate;
import java.util.List;

public record DetalleReservaDTO(

        Long id,

        LocalDate fechaIngreso,

        LocalDate fechaSalida,

        EstadoReserva estado,

        Double totalCalculado,

        ResumenHuespedDTO huesped,

        ResumenHabitacionDTO habitacion,

        List<ResumenServicioDTO> servicios
) {
}
