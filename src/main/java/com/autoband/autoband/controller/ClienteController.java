package com.autoband.autoband.controller;

import com.autoband.autoband.config.PaginationConfig;
import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.cliente.ClienteCreateRequest;
import com.autoband.autoband.dto.cliente.ClienteResponse;
import com.autoband.autoband.dto.cliente.ClienteUpdateRequest;
import com.autoband.autoband.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clientes")
@Validated
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public PagedResponse<ClienteResponse> list(@RequestParam int page, @RequestParam int size) {
        return clienteService.list(PaginationConfig.toPageable(page, size));
    }

    @GetMapping("/{id}")
    public ClienteResponse getById(@PathVariable Long id) {
        return clienteService.getById(id);
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> create(@Valid @RequestBody ClienteCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.create(request));
    }

    @PutMapping("/{id}")
    public ClienteResponse update(@PathVariable Long id, @Valid @RequestBody ClienteUpdateRequest request) {
        return clienteService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clienteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
