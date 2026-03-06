package com.autoband.autoband.dto.monitorproceso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MonitorProcesoUpdateRequest(
        @NotBlank @Size(max = 100) String nombre,
        @NotBlank @Size(max = 30) String canal,
        @NotNull Boolean activo
) {
}
