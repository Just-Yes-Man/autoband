package com.autoband.autoband.dto.modeloproducto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ModeloProductoUpdateRequest(
        @NotBlank @Size(max = 80) String tipo,
        @NotBlank @Size(max = 120) String qr,
        @NotNull @Min(1) Integer pesoEsperado,
        @NotBlank @Size(max = 40) String colorEsperado,
        @NotNull @Min(1) Integer alturaEsperada,
        @NotNull Boolean activo
) {
}
