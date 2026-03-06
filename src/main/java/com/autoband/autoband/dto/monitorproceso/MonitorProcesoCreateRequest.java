package com.autoband.autoband.dto.monitorproceso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MonitorProcesoCreateRequest(
        @NotBlank @Size(max = 100) String nombre,
        @Size(max = 30) String canal,
        Boolean activo
) {
}
