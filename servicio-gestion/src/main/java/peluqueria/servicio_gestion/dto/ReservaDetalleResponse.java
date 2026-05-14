package peluqueria.servicio_gestion.dto;

import peluqueria.servicio_gestion.model.Reserva;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReservaDetalleResponse {
    private Reserva reserva;
    private ClienteResumen cliente;
    private EmpleadoResumen empleado;
    private ServicioResumen servicio;
    private PagoResumen pago;
}
