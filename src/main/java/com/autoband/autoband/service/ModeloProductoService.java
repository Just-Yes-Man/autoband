package com.autoband.autoband.service;

import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoCreateRequest;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoResponse;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoUpdateRequest;
import com.autoband.autoband.exception.ConflictException;
import com.autoband.autoband.exception.ResourceNotFoundException;
import com.autoband.autoband.model.ModeloProducto;
import com.autoband.autoband.repository.ModeloProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ModeloProductoService {
    private final ModeloProductoRepository repository;

    public ModeloProductoService(ModeloProductoRepository repository) {
        this.repository = repository;
    }

    public PagedResponse<ModeloProductoResponse> list(Pageable pageable, Boolean activo) {
        Page<ModeloProducto> page = activo == null ? repository.findAll(pageable) : repository.findAllByActivo(activo, pageable);
        return new PagedResponse<>(
                page.map(this::toResponse).getContent(),
                new PagedResponse.PageMeta(page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages())
        );
    }

    public ModeloProductoResponse getById(Long id) {
        ModeloProducto model = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ModeloProducto no encontrado con id " + id));
        return toResponse(model);
    }

    public ModeloProductoResponse create(ModeloProductoCreateRequest request) {
        validateUnique(request.tipo(), request.qr(), null);

        ModeloProducto model = new ModeloProducto();
        model.setTipo(request.tipo().trim());
        model.setQr(request.qr().trim());
        model.setPesoEsperado(request.pesoEsperado());
        model.setColorEsperado(request.colorEsperado().trim());
        model.setAlturaEsperada(request.alturaEsperada());
        model.setActivo(request.activo());

        return toResponse(repository.save(model));
    }

    public ModeloProductoResponse update(Long id, ModeloProductoUpdateRequest request) {
        ModeloProducto model = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ModeloProducto no encontrado con id " + id));

        validateUnique(request.tipo(), request.qr(), model);

        model.setTipo(request.tipo().trim());
        model.setQr(request.qr().trim());
        model.setPesoEsperado(request.pesoEsperado());
        model.setColorEsperado(request.colorEsperado().trim());
        model.setAlturaEsperada(request.alturaEsperada());
        model.setActivo(request.activo());

        return toResponse(repository.save(model));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("ModeloProducto no encontrado con id " + id);
        }
        repository.deleteById(id);
    }

    private void validateUnique(String tipo, String qr, ModeloProducto current) {
        String cleanTipo = tipo.trim();
        String cleanQr = qr.trim();

        boolean tipoExists = repository.existsByTipoIgnoreCase(cleanTipo);
        boolean qrExists = repository.existsByQrIgnoreCase(cleanQr);

        if (current != null) {
            if (current.getTipo().equalsIgnoreCase(cleanTipo)) {
                tipoExists = false;
            }
            if (current.getQr().equalsIgnoreCase(cleanQr)) {
                qrExists = false;
            }
        }

        if (tipoExists) {
            throw new ConflictException("Ya existe un modelo con tipo " + cleanTipo);
        }
        if (qrExists) {
            throw new ConflictException("Ya existe un modelo con qr " + cleanQr);
        }
    }

    private ModeloProductoResponse toResponse(ModeloProducto model) {
        return new ModeloProductoResponse(
                model.getId(),
                model.getTipo(),
                model.getQr(),
                model.getPesoEsperado(),
                model.getColorEsperado(),
                model.getAlturaEsperada(),
                model.getActivo(),
                model.getCreatedAt());
    }
}
