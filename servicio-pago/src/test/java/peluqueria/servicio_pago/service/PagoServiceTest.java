package peluqueria.servicio_pago.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import peluqueria.servicio_pago.model.Pago;
import peluqueria.servicio_pago.repository.PagoRepository;
import peluqueria.servicio_pago.service.PagoService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PagoServiceTest {

    @Mock
    private PagoRepository pagoRepository;

    @InjectMocks
    private PagoService pagoService;

    @Test
    void obtenerTodos_retornaListaDePagos() {
        // Arrange
        Pago p1 = new Pago();
        Pago p2 = new Pago();
        when(pagoRepository.findAll()).thenReturn(List.of(p1, p2));

        // Act
        List<Pago> resultado = pagoService.obtenerTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(pagoRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_pagoExistente_retornaPago() {
        // Arrange
        Pago pago = new Pago();
        pago.setId(1L);
        pago.setMonto(new BigDecimal("10000"));
        pago.setEstadoPago("PAGADO");
        when(pagoRepository.findById(1L)).thenReturn(Optional.of(pago));

        // Act
        Optional<Pago> resultado = pagoService.obtenerPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals(new BigDecimal("10000"), resultado.get().getMonto());
        assertEquals("PAGADO", resultado.get().getEstadoPago());
        verify(pagoRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorId_pagoNoExistente_retornaVacio() {
        // Arrange
        when(pagoRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Pago> resultado = pagoService.obtenerPorId(99L);

        // Assert
        assertFalse(resultado.isPresent());
        verify(pagoRepository, times(1)).findById(99L);
    }

    @Test
    void crear_pagoValido_guardaYRetornaPago() {
        // Arrange
        Pago pago = new Pago();
        pago.setFechaPago(LocalDateTime.now());
        pago.setMonto(new BigDecimal("8000"));
        pago.setMetodoPago("EFECTIVO");
        pago.setEstadoPago("PAGADO");
        when(pagoRepository.save(pago)).thenReturn(pago);

        // Act
        Pago resultado = pagoService.crear(pago);

        // Assert
        assertNotNull(resultado);
        assertEquals("EFECTIVO", resultado.getMetodoPago());
        verify(pagoRepository, times(1)).save(pago);
    }

    @Test
    void actualizar_pagoExistente_retornaPagoActualizado() {
        // Arrange
        Pago existente = new Pago();
        existente.setId(1L);
        existente.setEstadoPago("PENDIENTE");

        Pago actualizado = new Pago();
        actualizado.setFechaPago(LocalDateTime.now());
        actualizado.setMonto(new BigDecimal("12000"));
        actualizado.setMetodoPago("TARJETA");
        actualizado.setEstadoPago("PAGADO");

        when(pagoRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(pagoRepository.save(any(Pago.class))).thenReturn(existente);

        // Act
        Optional<Pago> resultado = pagoService.actualizar(1L, actualizado);

        // Assert
        assertTrue(resultado.isPresent());
        verify(pagoRepository, times(1)).findById(1L);
        verify(pagoRepository, times(1)).save(existente);
    }

    @Test
    void eliminar_llamaDeleteById() {
        // Arrange
        doNothing().when(pagoRepository).deleteById(5L);

        // Act
        pagoService.eliminar(5L);

        // Assert
        verify(pagoRepository, times(1)).deleteById(5L);
    }
}
