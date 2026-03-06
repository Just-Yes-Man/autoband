package com.autoband.autoband.dto.monitorproceso;

import java.time.Instant;

public record MonitorProcesoResponse(
        Long id,
        String nombre,
        String canal,
        Boolean activo,
        Instant createdAt
) {
}
