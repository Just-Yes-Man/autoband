package com.autoband.autoband.integration;

import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.cliente.ClienteCreateRequest;
import com.autoband.autoband.dto.cliente.ClienteResponse;
import com.autoband.autoband.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ClienteContractIT extends BaseIntegrationTest {

    @Autowired
    private ClienteService clienteService;

    @Test
    void listAndCreateContract() {
        ClienteResponse created = clienteService.create(new ClienteCreateRequest("cliente-contrato", "12345678"));
        assertNotNull(created.id());

        PagedResponse<ClienteResponse> page = clienteService.list(PageRequest.of(0, 10));
        assertNotNull(page.items());
    }
}
