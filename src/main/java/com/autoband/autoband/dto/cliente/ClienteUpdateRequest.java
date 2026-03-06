package com.autoband.autoband.dto.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteUpdateRequest(
        @NotBlank @Size(max = 120) String nombre,
        @Size(min = 8, max = 255) String contrasena
) {
}
