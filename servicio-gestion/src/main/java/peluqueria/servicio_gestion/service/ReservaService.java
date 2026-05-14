package peluqueria.servicio_gestion.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import peluqueria.servicio_gestion.dto.ClienteResumen;
import peluqueria.servicio_gestion.dto.EmpleadoResumen;
import peluqueria.servicio_gestion.dto.PagoResumen;
import peluqueria.servicio_gestion.dto.ReservaDetalleResponse;
import peluqueria.servicio_gestion.dto.ServicioResumen;
import peluqueria.servicio_gestion.exception.RecursoNoEncontradoException;
import peluqueria.servicio_gestion.exception.ReglaNegocioException;
import peluqueria.servicio_gestion.exception.ServicioExternoException;
import peluqueria.servicio_gestion.model.Reserva;
import peluqueria.servicio_gestion.repository.ReservaRepository;

@Service
public class ReservaService {

    private static final Set<String> ESTADOS_VALIDOS = Set.of(
            "RESERVADA", "CONFIRMADA", "PAGADA", "PENDIENTE", "CANCELADA");

    private final ReservaRepository reservaRepository;
    private final WebClient webClient;

    public ReservaService(ReservaRepository reservaRepository, WebClient webClient) {
        this.reservaRepository = reservaRepository;
        this.webClient = webClient;
    }

    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAll();
    }

    public Optional<Reserva> obtenerPorId(Long id) {
        return reservaRepository.findById(id);
    }

    public ReservaDetalleResponse obtenerDetalle(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reserva no encontrada"));

        ClienteResumen cliente = obtenerCliente(reserva.getClienteId());
        EmpleadoResumen empleado = obtenerEmpleado(reserva.getEmpleadoId());
        ServicioResumen servicio = obtenerServicio(reserva.getServicioId());
        PagoResumen pago = reserva.getPagoId() != null ? obtenerPago(reserva.getPagoId()) : null;

        return new ReservaDetalleResponse(reserva, cliente, empleado, servicio, pago);
    }

    public Reserva crear(Reserva reserva) {
        validarReserva(reserva);
        return reservaRepository.save(reserva);
    }

    public Optional<Reserva> actualizar(Long id, Reserva reservaActualizada) {
        validarReserva(reservaActualizada);

        return reservaRepository.findById(id)
                .map(reserva -> {
                    reserva.setFechaReserva(reservaActualizada.getFechaReserva());
                    reserva.setHoraReserva(reservaActualizada.getHoraReserva());
                    reserva.setEstadoReserva(reservaActualizada.getEstadoReserva());
                    reserva.setClienteId(reservaActualizada.getClienteId());
                    reserva.setEmpleadoId(reservaActualizada.getEmpleadoId());
                    reserva.setServicioId(reservaActualizada.getServicioId());
                    reserva.setPagoId(reservaActualizada.getPagoId());
                    reserva.setObservaciones(reservaActualizada.getObservaciones());
                    return reservaRepository.save(reserva);
                });
    }

    public void eliminar(Long id) {
        reservaRepository.deleteById(id);
    }

    private void validarReserva(Reserva reserva) {
        if (reserva.getFechaReserva().isBefore(LocalDate.now())) {
            throw new ReglaNegocioException("La fecha de la reserva no puede ser anterior al dia actual");
        }

        if (!ESTADOS_VALIDOS.contains(reserva.getEstadoReserva().toUpperCase())) {
            throw new ReglaNegocioException("El estado de la reserva no es valido");
        }

        EmpleadoResumen empleado = obtenerEmpleado(reserva.getEmpleadoId());
        if (!"ACTIVO".equalsIgnoreCase(empleado.getEstado())) {
            throw new ReglaNegocioException("El empleado seleccionado no se encuentra activo");
        }

        ServicioResumen servicio = obtenerServicio(reserva.getServicioId());
        if (!"DISPONIBLE".equalsIgnoreCase(servicio.getEstado())) {
            throw new ReglaNegocioException("El servicio seleccionado no esta disponible");
        }

        obtenerCliente(reserva.getClienteId());

        if (reserva.getPagoId() != null) {
            PagoResumen pago = obtenerPago(reserva.getPagoId());
            if ("CANCELADA".equalsIgnoreCase(reserva.getEstadoReserva())
                    && "PAGADO".equalsIgnoreCase(pago.getEstadoPago())) {
                throw new ReglaNegocioException("No se puede cancelar una reserva ya pagada");
            }
        }
    }

    private ClienteResumen obtenerCliente(Long id) {
        return consumirServicio("http://localhost:8082/clientes/" + id, ClienteResumen.class, "cliente");
    }

    private EmpleadoResumen obtenerEmpleado(Long id) {
        return consumirServicio("http://localhost:8083/empleados/" + id, EmpleadoResumen.class, "empleado");
    }

    private ServicioResumen obtenerServicio(Long id) {
        return consumirServicio("http://localhost:8086/servicios/" + id, ServicioResumen.class, "servicio");
    }

    private PagoResumen obtenerPago(Long id) {
        return consumirServicio("http://localhost:8085/pagos/" + id, PagoResumen.class, "pago");
    }

    private <T> T consumirServicio(String url, Class<T> responseType, String nombreServicio) {
        try {
            return webClient.get()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(responseType)
                    .block();
        } catch (WebClientResponseException.NotFound ex) {
            throw new RecursoNoEncontradoException("No se encontro el " + nombreServicio + " asociado a la reserva");
        } catch (WebClientResponseException ex) {
            throw new ServicioExternoException("Fallo la comunicacion con el microservicio de " + nombreServicio);
        } catch (Exception ex) {
            throw new ServicioExternoException("No fue posible conectar con el microservicio de " + nombreServicio);
        }
    }
}
