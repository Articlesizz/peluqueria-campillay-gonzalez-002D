package peluqueria.servicio_gestion.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ServicioResumen {
    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer duracionMinutos;
    private String estado;
}
