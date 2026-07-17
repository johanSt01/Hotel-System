package com.app.hotelsystem.DTO.HuespedDTO;

import com.app.hotelsystem.Model.PerfilContacto;

public record DetalleHuespedDTO(
        Long id,

        String nombre,

        String apellido,

        String documentoIdentidad,

        String email,

        PerfilContacto perfilContacto
) {
}
