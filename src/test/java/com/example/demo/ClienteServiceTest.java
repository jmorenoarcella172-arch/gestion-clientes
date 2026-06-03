package com.example.demo;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteService service;

    @Test
    void crearCliente_exitoso() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Ana");
        cliente.setEmail("ana@test.com");

        when(repository.findByEmail("ana@test.com"))
                .thenReturn(Optional.empty());
        when(repository.save(cliente)).thenReturn(cliente);

        Cliente resultado = service.crear(cliente);

        assertEquals("Ana", resultado.getNombre());
        verify(repository).save(cliente);
    }

    @Test
    void crearCliente_emailDuplicado_lanzaExcepcion() {
        Cliente existente = new Cliente();
        existente.setEmail("ana@test.com");

        when(repository.findByEmail("ana@test.com"))
                .thenReturn(Optional.of(existente));

        Cliente nuevo = new Cliente();
        nuevo.setEmail("ana@test.com");

        assertThrows(RuntimeException.class, () -> service.crear(nuevo));
        verify(repository, never()).save(any());
    }

    @Test
    void obtenerPorId_noExiste_lanzaExcepcion() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.obtenerPorId(99L));
    }
}