package peluqueria.servicio_gestion.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import peluqueria.servicio_gestion.dto.EmpleadoResumen;
import peluqueria.servicio_gestion.exception.ReglaNegocioException;
import peluqueria.servicio_gestion.model.Reserva;
import peluqueria.servicio_gestion.repository.ReservaRepository;
import peluqueria.servicio_gestion.service.ReservaService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @Mock
    private WebClient.Builder webClientBuilder;

    @Mock
    private WebClient webClient;

    @Mock
    @SuppressWarnings("rawtypes")
    private WebClient.RequestHeadersUriSpec requestHeadersUriSpec;

    @Mock
    @SuppressWarnings("rawtypes")
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @InjectMocks
    private ReservaService reservaService;

    // ----------------------------------------------------------------
    // Tests que NO invocan WebClient (validaciones de negocio tempranas)
    // ----------------------------------------------------------------

    @Test
    void obtenerTodas_retornaListaDeReservas() {
        // Arrange
        Reserva r1 = new Reserva();
        Reserva r2 = new Reserva();
        when(reservaRepository.findAll()).thenReturn(List.of(r1, r2));

        // Act
        List<Reserva> resultado = reservaService.obtenerTodas();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(reservaRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_reservaExistente_retornaReserva() {
        // Arrange
        Reserva reserva = new Reserva();
        reserva.setId(1L);
        reserva.setEstadoReserva("CONFIRMADA");
        when(reservaRepository.findById(1L)).thenReturn(Optional.of(reserva));

        // Act
        Optional<Reserva> resultado = reservaService.obtenerPorId(1L);

        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("CONFIRMADA", resultado.get().getEstadoReserva());
        verify(reservaRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorId_reservaNoExistente_retornaVacio() {
        // Arrange
        when(reservaRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Reserva> resultado = reservaService.obtenerPorId(99L);

        // Assert
        assertFalse(resultado.isPresent());
        verify(reservaRepository, times(1)).findById(99L);
    }

    @Test
    void crear_conFechaAnteriorAHoy_lanzaReglaNegocioException() {
        // Arrange
        Reserva reserva = new Reserva();
        reserva.setFechaReserva(LocalDate.now().minusDays(1));
        reserva.setHoraReserva("10:00");
        reserva.setEstadoReserva("RESERVADA");
        reserva.setClienteId(1L);
        reserva.setEmpleadoId(1L);
        reserva.setServicioId(1L);

        // Act & Assert
        ReglaNegocioException ex = assertThrows(ReglaNegocioException.class,
                () -> reservaService.crear(reserva));
        assertTrue(ex.getMessage().contains("fecha"));
        verifyNoInteractions(webClientBuilder);
    }

    @Test
    void crear_conEstadoInvalido_lanzaReglaNegocioException() {
        // Arrange
        Reserva reserva = new Reserva();
        reserva.setFechaReserva(LocalDate.now().plusDays(1));
        reserva.setHoraReserva("10:00");
        reserva.setEstadoReserva("ESTADO_INVALIDO");
        reserva.setClienteId(1L);
        reserva.setEmpleadoId(1L);
        reserva.setServicioId(1L);

        // Act & Assert
        ReglaNegocioException ex = assertThrows(ReglaNegocioException.class,
                () -> reservaService.crear(reserva));
        assertTrue(ex.getMessage().toLowerCase().contains("estado"));
        verifyNoInteractions(webClientBuilder);
    }

    @Test
    void eliminar_llamaDeleteById() {
        // Arrange
        doNothing().when(reservaRepository).deleteById(1L);

        // Act
        reservaService.eliminar(1L);

        // Assert
        verify(reservaRepository, times(1)).deleteById(1L);
    }

    // ----------------------------------------------------------------
    // Test con WebClient mockeado: empleado INACTIVO lanza excepcion
    // ----------------------------------------------------------------

    @Test
    @SuppressWarnings("unchecked")
    void crear_empleadoInactivo_lanzaReglaNegocioException() {
        // Arrange
        Reserva reserva = new Reserva();
        reserva.setFechaReserva(LocalDate.now().plusDays(1));
        reserva.setHoraReserva("10:00");
        reserva.setEstadoReserva("RESERVADA");
        reserva.setClienteId(1L);
        reserva.setEmpleadoId(1L);
        reserva.setServicioId(1L);

        EmpleadoResumen empleadoInactivo = new EmpleadoResumen();
        empleadoInactivo.setEstado("INACTIVO");

        // Mock de cadena WebClient
        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(anyString())).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(EmpleadoResumen.class)).thenReturn(Mono.just(empleadoInactivo));

        // Act & Assert
        ReglaNegocioException ex = assertThrows(ReglaNegocioException.class,
                () -> reservaService.crear(reserva));
        assertTrue(ex.getMessage().toLowerCase().contains("empleado"));
    }
}
