package peluqueria.servicio_gestion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PagoResumen {
    private Long id;
    private LocalDateTime fechaPago;
    private BigDecimal monto;
    private String metodoPago;
    private String estadoPago;
    private String referencia;
}
