package com.autoband.autoband.service;

import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoCreateRequest;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoResponse;
import com.autoband.autoband.dto.monitorproceso.MonitorProcesoUpdateRequest;
import com.autoband.autoband.exception.ResourceNotFoundException;
import com.autoband.autoband.model.MonitorProceso;
import com.autoband.autoband.repository.MonitorProcesoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MonitorProcesoService {
    private final MonitorProcesoRepository repository;

    public MonitorProcesoService(MonitorProcesoRepository repository) {
        this.repository = repository;
    }

    public PagedResponse<MonitorProcesoResponse> list(Pageable pageable, Boolean activo) {
        Page<MonitorProceso> page = activo == null ? repository.findAll(pageable) : repository.findAllByActivo(activo, pageable);
        return new PagedResponse<>(
                page.map(this::toResponse).getContent(),
                new PagedResponse.PageMeta(page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages())
        );
    }

    public MonitorProcesoResponse getById(Long id) {
        MonitorProceso monitor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MonitorProceso no encontrado con id " + id));
        return toResponse(monitor);
    }

    public MonitorProcesoResponse create(MonitorProcesoCreateRequest request) {
        MonitorProceso monitor = new MonitorProceso();
        monitor.setNombre(request.nombre().trim());
        monitor.setCanal(request.canal());
        monitor.setActivo(request.activo());
        return toResponse(repository.save(monitor));
    }

    public MonitorProcesoResponse update(Long id, MonitorProcesoUpdateRequest request) {
        MonitorProceso monitor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MonitorProceso no encontrado con id " + id));

        monitor.setNombre(request.nombre().trim());
        monitor.setCanal(request.canal().trim());
        monitor.setActivo(request.activo());

        return toResponse(repository.save(monitor));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("MonitorProceso no encontrado con id " + id);
        }
        repository.deleteById(id);
    }

    private MonitorProcesoResponse toResponse(MonitorProceso monitor) {
        return new MonitorProcesoResponse(
                monitor.getId(),
                monitor.getNombre(),
                monitor.getCanal(),
                monitor.getActivo(),
                monitor.getCreatedAt());
    }
}
