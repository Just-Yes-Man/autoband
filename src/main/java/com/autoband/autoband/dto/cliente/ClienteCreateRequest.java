package com.autoband.autoband.dto.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteCreateRequest(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Size(min = 8, max = 255) String contrasena
) {
}
