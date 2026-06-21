package peluqueria.servicio_empleado.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import peluqueria.servicio_empleado.model.Empleado;
import peluqueria.servicio_empleado.repository.EmpleadoRepository;
import peluqueria.servicio_empleado.service.EmpleadoService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private EmpleadoService empleadoService;

    @Test
    void obtenerTodos_retornaListaDeEmpleados() {
        // Arrange
        Empleado e1 = new Empleado();
        Empleado e2 = new Empleado();
        when(empleadoRepository.findAll()).thenReturn(List.of(e1, e2));

        // Act
        List<Empleado> resultado = empleadoService.obtenerTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(empleadoRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_empleadoExistente_retornaEmpleado() {
        // Arrange
        Empleado empleado = new Empleado();
        empleado.setId(1L);
        empleado.setNombres("Juan");
        empleado.setEstado("ACTIVO");
        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(empleado));

        // Act
        Optional<Empleado> resultado = empleadoService.obtenerPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Juan", resultado.get().getNombres());
        assertEquals("ACTIVO", resultado.get().getEstado());
        verify(empleadoRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorId_empleadoNoExistente_retornaVacio() {
        // Arrange
        when(empleadoRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Empleado> resultado = empleadoService.obtenerPorId(99L);

        // Assert
        assertFalse(resultado.isPresent());
        verify(empleadoRepository, times(1)).findById(99L);
    }

    @Test
    void crear_empleadoValido_guardaYRetornaEmpleado() {
        // Arrange
        Empleado empleado = new Empleado();
        empleado.setNombres("Pedro");
        empleado.setCargo("Estilista");
        empleado.setEstado("ACTIVO");
        when(empleadoRepository.save(empleado)).thenReturn(empleado);

        // Act
        Empleado resultado = empleadoService.crear(empleado);

        // Assert
        assertNotNull(resultado);
        assertEquals("Pedro", resultado.getNombres());
        verify(empleadoRepository, times(1)).save(empleado);
    }

    @Test
    void actualizar_empleadoExistente_retornaEmpleadoActualizado() {
        // Arrange
        Empleado existente = new Empleado();
        existente.setId(1L);
        existente.setEstado("INACTIVO");

        Empleado actualizado = new Empleado();
        actualizado.setNombres("Juan");
        actualizado.setApellidos("Perez");
        actualizado.setCargo("Senior");
        actualizado.setEstado("ACTIVO");

        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(existente);

        // Act
        Optional<Empleado> resultado = empleadoService.actualizar(1L, actualizado);

        // Assert
        assertTrue(resultado.isPresent());
        verify(empleadoRepository, times(1)).findById(1L);
        verify(empleadoRepository, times(1)).save(existente);
    }

    @Test
    void eliminar_llamaDeleteById() {
        // Arrange
        doNothing().when(empleadoRepository).deleteById(2L);

        // Act
        empleadoService.eliminar(2L);

        // Assert
        verify(empleadoRepository, times(1)).deleteById(2L);
    }
}
