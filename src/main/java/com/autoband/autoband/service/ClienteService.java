package com.autoband.autoband.service;

import com.autoband.autoband.dto.PagedResponse;
import com.autoband.autoband.dto.cliente.ClienteCreateRequest;
import com.autoband.autoband.dto.cliente.ClienteResponse;
import com.autoband.autoband.dto.cliente.ClienteUpdateRequest;
import com.autoband.autoband.exception.ConflictException;
import com.autoband.autoband.exception.ResourceNotFoundException;
import com.autoband.autoband.model.Cliente;
import com.autoband.autoband.repository.ClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(ClienteRepository clienteRepository, PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public PagedResponse<ClienteResponse> list(Pageable pageable) {
        Page<Cliente> page = clienteRepository.findAll(pageable);
        return new PagedResponse<>(
                page.map(this::toResponse).getContent(),
                new PagedResponse.PageMeta(page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages())
        );
    }

    public ClienteResponse getById(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id " + id));
        return toResponse(cliente);
    }

    public ClienteResponse create(ClienteCreateRequest request) {
        if (clienteRepository.existsByNombreIgnoreCase(request.nombre())) {
            throw new ConflictException("Ya existe un cliente con nombre " + request.nombre());
        }
        Cliente cliente = new Cliente();
        cliente.setNombre(request.nombre().trim());
        cliente.setContrasena(passwordEncoder.encode(request.contrasena()));
        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteResponse update(Long id, ClienteUpdateRequest request) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id " + id));

        String nombre = request.nombre().trim();
        if (!cliente.getNombre().equalsIgnoreCase(nombre) && clienteRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ConflictException("Ya existe un cliente con nombre " + nombre);
        }

        cliente.setNombre(nombre);
        if (request.contrasena() != null && !request.contrasena().isBlank()) {
            cliente.setContrasena(passwordEncoder.encode(request.contrasena()));
        }

        return toResponse(clienteRepository.save(cliente));
    }

    public void delete(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente no encontrado con id " + id);
        }
        clienteRepository.deleteById(id);
    }

    private ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(cliente.getId(), cliente.getNombre());
    }
}
