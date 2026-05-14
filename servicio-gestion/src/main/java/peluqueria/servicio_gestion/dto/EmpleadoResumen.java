package peluqueria.servicio_gestion.dto;

import lombok.Data;

@Data
public class EmpleadoResumen {
    private Long id;
    private String run;
    private String nombres;
    private String apellidos;
    private String cargo;
    private String especialidad;
    private String estado;
}
