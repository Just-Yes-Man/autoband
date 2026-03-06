package com.autoband.autoband.controller;

import com.autoband.autoband.config.PaginationConfig;
import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoCreateRequest;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoResponse;
import com.autoband.autoband.dto.modeloproducto.ModeloProductoUpdateRequest;
import com.autoband.autoband.service.ModeloProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/modelos-producto")
@Validated
public class ModeloProductoController {
    private final ModeloProductoService service;

    public ModeloProductoController(ModeloProductoService service) {
        this.service = service;
    }

    @GetMapping
    public PagedResponse<ModeloProductoResponse> list(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) Boolean activo) {
        return service.list(PaginationConfig.toPageable(page, size), activo);
    }

    @GetMapping("/{id}")
    public ModeloProductoResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<ModeloProductoResponse> create(@Valid @RequestBody ModeloProductoCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ModeloProductoResponse update(@PathVariable Long id, @Valid @RequestBody ModeloProductoUpdateRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
