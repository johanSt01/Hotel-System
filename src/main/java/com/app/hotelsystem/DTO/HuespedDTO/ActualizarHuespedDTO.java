package com.app.hotelsystem.DTO.HuespedDTO;

import com.app.hotelsystem.DTO.PerfilContactoDTO.PerfilContactoDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ActualizarHuespedDTO(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 200, message = "El nombre no puede exceder los 200 caracteres")
        String nombre,

        @Size(max = 200, message = "El apellido no puede exceder los 200 caracteres")
        String apellido,

        @NotBlank(message = "El numero de identificación es obligatorio")
        String documentoIdentidad,

        @Email(message = "El correo no tiene un formato valido")
        String email,

        @Valid
        PerfilContactoDTO perfilContacto
) {
}
