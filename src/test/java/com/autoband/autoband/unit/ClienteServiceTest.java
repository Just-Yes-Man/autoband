package com.autoband.autoband.unit;

import com.autoband.autoband.dto.cliente.ClienteCreateRequest;
import com.autoband.autoband.exception.ConflictException;
import com.autoband.autoband.model.Cliente;
import com.autoband.autoband.repository.ClienteRepository;
import com.autoband.autoband.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService service;

    @Test
    void shouldFailWhenNombreAlreadyExists() {
        when(clienteRepository.existsByNombreIgnoreCase("duplicado")).thenReturn(true);
        assertThrows(ConflictException.class, () -> service.create(new ClienteCreateRequest("duplicado", "12345678")));
    }

    @Test
    void shouldEncodePasswordOnCreate() {
        when(clienteRepository.existsByNombreIgnoreCase("nuevo")).thenReturn(false);
        when(passwordEncoder.encode("12345678")).thenReturn("hash");
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.create(new ClienteCreateRequest("nuevo", "12345678"));
    }
}
