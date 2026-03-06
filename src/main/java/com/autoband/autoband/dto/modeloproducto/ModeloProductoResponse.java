package com.autoband.autoband.dto.modeloproducto;

import java.time.Instant;

public record ModeloProductoResponse(
        Long id,
        String tipo,
        String qr,
        Integer pesoEsperado,
        String colorEsperado,
        Integer alturaEsperada,
        Boolean activo,
        Instant createdAt
) {
}
