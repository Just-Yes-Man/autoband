package com.autoband.autoband.unit;

import com.autoband.autoband.dto.monitorproceso.MonitorProcesoCreateRequest;
import com.autoband.autoband.model.MonitorProceso;
import com.autoband.autoband.repository.MonitorProcesoRepository;
import com.autoband.autoband.service.MonitorProcesoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MonitorProcesoServiceTest {

    @Mock
    private MonitorProcesoRepository repository;

    @InjectMocks
    private MonitorProcesoService service;

    @Test
    void shouldCreateWithDefaults() {
        when(repository.save(any(MonitorProceso.class))).thenAnswer(invocation -> invocation.getArgument(0));
        service.create(new MonitorProcesoCreateRequest("monitor", null, null));
    }
}
