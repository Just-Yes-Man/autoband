package com.autoband.autoband.integration;

import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoCreateRequest;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoResponse;
import com.autoband.autoband.service.ModeloProductoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ModeloProductoContractIT extends BaseIntegrationTest {

    @Autowired
    private ModeloProductoService service;

    @Test
    void listAndCreateContract() {
        ModeloProductoResponse created = service.create(new ModeloProductoCreateRequest(
                "tipo-contrato", "qr-contrato", 1, "rojo", 1, true
        ));
        assertNotNull(created.id());

        PagedResponse<ModeloProductoResponse> page = service.list(PageRequest.of(0, 10), null);
        assertNotNull(page.items());
    }
}
