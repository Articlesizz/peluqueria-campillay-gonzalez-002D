package peluqueria.servicio_gestion.dto;

import lombok.Data;

@Data
public class ClienteResumen {
    private Long id;
    private String run;
    private String nombres;
    private String apellidos;
    private String telefono;
}
