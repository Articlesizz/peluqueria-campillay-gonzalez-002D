package peluqueria.servicio_servicio.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import peluqueria.servicio_servicio.model.ServicioPeluqueria;
import peluqueria.servicio_servicio.repository.ServicioRepository;
import peluqueria.servicio_servicio.service.ServicioPeluqueriaService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServicioPeluqueriaServiceTest {

    @Mock
    private ServicioRepository servicioRepository;

    @InjectMocks
    private ServicioPeluqueriaService servicioPeluqueriaService;

    @Test
    void obtenerTodos_retornaListaDeServicios() {
        // Arrange
        ServicioPeluqueria s1 = new ServicioPeluqueria();
        ServicioPeluqueria s2 = new ServicioPeluqueria();
        when(servicioRepository.findAll()).thenReturn(List.of(s1, s2));

        // Act
        List<ServicioPeluqueria> resultado = servicioPeluqueriaService.obtenerTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(servicioRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_servicioExistente_retornaServicio() {
        // Arrange
        ServicioPeluqueria servicio = new ServicioPeluqueria();
        servicio.setId(1L);
        servicio.setNombre("Corte Clasico");
        servicio.setPrecio(new BigDecimal("8000"));
        when(servicioRepository.findById(1L)).thenReturn(Optional.of(servicio));

        // Act
        Optional<ServicioPeluqueria> resultado = servicioPeluqueriaService.obtenerPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Corte Clasico", resultado.get().getNombre());
        assertEquals(new BigDecimal("8000"), resultado.get().getPrecio());
        verify(servicioRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorId_servicioNoExistente_retornaVacio() {
        // Arrange
        when(servicioRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<ServicioPeluqueria> resultado = servicioPeluqueriaService.obtenerPorId(99L);

        // Assert
        assertFalse(resultado.isPresent());
        verify(servicioRepository, times(1)).findById(99L);
    }

    @Test
    void crear_servicioValido_guardaYRetornaServicio() {
        // Arrange
        ServicioPeluqueria servicio = new ServicioPeluqueria();
        servicio.setNombre("Tinte");
        servicio.setPrecio(new BigDecimal("15000"));
        servicio.setEstado("DISPONIBLE");
        when(servicioRepository.save(servicio)).thenReturn(servicio);

        // Act
        ServicioPeluqueria resultado = servicioPeluqueriaService.crear(servicio);

        // Assert
        assertNotNull(resultado);
        assertEquals("Tinte", resultado.getNombre());
        verify(servicioRepository, times(1)).save(servicio);
    }

    @Test
    void actualizar_servicioExistente_retornaServicioActualizado() {
        // Arrange
        ServicioPeluqueria existente = new ServicioPeluqueria();
        existente.setId(1L);
        existente.setPrecio(new BigDecimal("5000"));

        ServicioPeluqueria actualizado = new ServicioPeluqueria();
        actualizado.setNombre("Corte Premium");
        actualizado.setPrecio(new BigDecimal("12000"));
        actualizado.setEstado("DISPONIBLE");

        when(servicioRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(servicioRepository.save(any(ServicioPeluqueria.class))).thenReturn(existente);

        // Act
        Optional<ServicioPeluqueria> resultado = servicioPeluqueriaService.actualizar(1L, actualizado);

        // Assert
        assertTrue(resultado.isPresent());
        verify(servicioRepository, times(1)).findById(1L);
        verify(servicioRepository, times(1)).save(existente);
    }

    @Test
    void eliminar_llamaDeleteById() {
        // Arrange
        doNothing().when(servicioRepository).deleteById(3L);

        // Act
        servicioPeluqueriaService.eliminar(3L);

        // Assert
        verify(servicioRepository, times(1)).deleteById(3L);
    }
}
