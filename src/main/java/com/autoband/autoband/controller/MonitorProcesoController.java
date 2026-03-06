package com.autoband.autoband.controller;

import com.autoband.autoband.config.PaginationConfig;
import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoCreateRequest;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoResponse;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoUpdateRequest;
import com.autoband.autoband.service.MonitorProcesoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/monitores-proceso")
@Validated
public class MonitorProcesoController {
    private final MonitorProcesoService service;

    public MonitorProcesoController(MonitorProcesoService service) {
        this.service = service;
    }

    @GetMapping
    public PagedResponse<MonitorProcesoResponse> list(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) Boolean activo) {
        return service.list(PaginationConfig.toPageable(page, size), activo);
    }

    @GetMapping("/{id}")
    public MonitorProcesoResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<MonitorProcesoResponse> create(@Valid @RequestBody MonitorProcesoCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public MonitorProcesoResponse update(@PathVariable Long id, @Valid @RequestBody MonitorProcesoUpdateRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
