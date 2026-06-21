package peluqueria.servicio_cliente.service;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import peluqueria.servicio_cliente.model.Cliente;
import peluqueria.servicio_cliente.repository.ClienteRepository;
import peluqueria.servicio_cliente.service.ClienteService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    void obtenerTodos_retornaListaDeClientes() {
        // Arrange
        Cliente c1 = new Cliente();
        Cliente c2 = new Cliente();
        when(clienteRepository.findAll()).thenReturn(List.of(c1, c2));

        // Act
        List<Cliente> resultado = clienteService.obtenerTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(clienteRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_clienteExistente_retornaCliente() {
        // Arrange
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombres("Emilio");
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        // Act
        Optional<Cliente> resultado = clienteService.obtenerPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Emilio", resultado.get().getNombres());
        verify(clienteRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorId_clienteNoExistente_retornaVacio() {
        // Arrange
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Cliente> resultado = clienteService.obtenerPorId(99L);

        // Assert
        assertFalse(resultado.isPresent());
        verify(clienteRepository, times(1)).findById(99L);
    }

    @Test
    void crear_clienteValido_guardaYRetornaCliente() {
        // Arrange
        Cliente cliente = new Cliente();
        cliente.setNombres("Martina");
        cliente.setApellidos("Gonzalez");
        when(clienteRepository.save(cliente)).thenReturn(cliente);

        // Act
        Cliente resultado = clienteService.crear(cliente);

        // Assert
        assertNotNull(resultado);
        assertEquals("Martina", resultado.getNombres());
        verify(clienteRepository, times(1)).save(cliente);
    }

    @Test
    void actualizar_clienteExistente_retornaClienteActualizado() {
        // Arrange
        Cliente existente = new Cliente();
        existente.setId(1L);
        existente.setNombres("Viejo");

        Cliente actualizado = new Cliente();
        actualizado.setNombres("Nuevo");
        actualizado.setApellidos("Apellido");

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(existente);

        // Act
        Optional<Cliente> resultado = clienteService.actualizar(1L, actualizado);

        // Assert
        assertTrue(resultado.isPresent());
        verify(clienteRepository, times(1)).findById(1L);
        verify(clienteRepository, times(1)).save(existente);
    }

    @Test
    void eliminar_llamaDeleteById() {
        // Arrange
        doNothing().when(clienteRepository).deleteById(1L);

        // Act
        clienteService.eliminar(1L);

        // Assert
        verify(clienteRepository, times(1)).deleteById(1L);
    }
}
