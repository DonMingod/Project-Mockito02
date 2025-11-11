package com.huisa.service;

import com.huisa.model.Cliente;
import com.huisa.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testListarCliente(){
        when(clienteRepository.findAll()).thenReturn(
                Arrays.asList(
                        new Cliente(1L, "Ana", "ana@gmail.com", 25),
                        new Cliente(2L, "Luis", "luis@gmail.com", 30)
                )
        );

        List<Cliente> lista = clienteService.list();
        assertEquals(2, lista.size());
        verify(clienteRepository).findAll();
    }

    @Test
    void testCreateCliente(){
        Cliente cliente = new Cliente(1L, "evelin", "eve@gmail.com", 20);
                when (clienteRepository.save(cliente)).thenReturn(cliente);
                Cliente result = clienteService.create(cliente);

                assertEquals("evelin" , result.getNombre());
                verify(clienteRepository).save(cliente);
    }

    @Test
    void testBuscarClientes(){
        Cliente cliente = new Cliente(1L, "Pedro", "pedro@gmail.com" , 33);

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Cliente result = clienteService.buscar(1L);
        assertNotNull(result);
        assertEquals("Pedro", result.getNombre());

    }

    @Test
    void testActualizarCliente() {
        Cliente actualizado =
                new Cliente(1L, "Maria", "maria@gmail.com", 28);

        when(clienteRepository.save(actualizado)).thenReturn(actualizado);

        Cliente result = clienteService.update(1L, actualizado);

        assertEquals("Maria", result.getNombre());
        verify(clienteRepository).save(actualizado);
    }

    @Test
    void testEliminarCliente() {
        when(clienteRepository.existsById(1L)).thenReturn(true);

        boolean result = clienteService.delete(1L);

        assertTrue(result);
        verify(clienteRepository).deleteById(1L);
    }

    @Test
    void testEliminarClienteFail() {
        when(clienteRepository.existsById(1L)).thenReturn(false);

        boolean result = clienteService.delete(1L);

        assertFalse(result);

    }



}
