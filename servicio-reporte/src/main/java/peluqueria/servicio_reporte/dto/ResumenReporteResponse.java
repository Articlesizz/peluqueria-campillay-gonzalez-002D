package peluqueria.servicio_reporte.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumenReporteResponse {
    private Long totalReservas;
    private Long reservasConfirmadas;
    private Long reservasCanceladas;
    private Long totalPagos;
    private BigDecimal ingresoTotal;
    private String periodoConsultado;
}
