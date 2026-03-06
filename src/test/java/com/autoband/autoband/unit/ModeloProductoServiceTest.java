package com.autoband.autoband.unit;

import com.autoband.autoband.dto.modeloproducto.ModeloProductoCreateRequest;
import com.autoband.autoband.exception.ConflictException;
import com.autoband.autoband.model.ModeloProducto;
import com.autoband.autoband.repository.ModeloProductoRepository;
import com.autoband.autoband.service.ModeloProductoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ModeloProductoServiceTest {

    @Mock
    private ModeloProductoRepository repository;

    @InjectMocks
    private ModeloProductoService service;

    @Test
    void shouldFailWhenTipoAlreadyExists() {
        when(repository.existsByTipoIgnoreCase("tipo")).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.create(new ModeloProductoCreateRequest(
                "tipo", "qr", 1, "rojo", 1, true
        )));
    }

    @Test
    void shouldCreateSuccessfully() {
        when(repository.existsByTipoIgnoreCase("tipo-ok")).thenReturn(false);
        when(repository.existsByQrIgnoreCase("qr-ok")).thenReturn(false);
        when(repository.save(any(ModeloProducto.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.create(new ModeloProductoCreateRequest("tipo-ok", "qr-ok", 10, "azul", 20, true));
    }
}
