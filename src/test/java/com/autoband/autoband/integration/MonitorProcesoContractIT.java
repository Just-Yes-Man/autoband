package com.autoband.autoband.integration;

import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoCreateRequest;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoResponse;
import com.autoband.autoband.service.MonitorProcesoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class MonitorProcesoContractIT extends BaseIntegrationTest {

    @Autowired
    private MonitorProcesoService service;

    @Test
    void listAndCreateContract() {
        MonitorProcesoResponse created = service.create(new MonitorProcesoCreateRequest("monitor-contrato", null, null));
        assertNotNull(created.id());

        PagedResponse<MonitorProcesoResponse> page = service.list(PageRequest.of(0, 10), null);
        assertNotNull(page.items());
    }
}
