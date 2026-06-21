package peluqueria.servicio_horario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "horario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "empleado_id", nullable = false)
    private Long empleadoId;

    @NotBlank
    @Size(max = 15)
    @Column(name = "dia_semana", nullable = false, length = 15)
    private String diaSemana;

    @NotBlank
    @Size(max = 10)
    @Column(name = "hora_inicio", nullable = false, length = 10)
    private String horaInicio;

    @NotBlank
    @Size(max = 10)
    @Column(name = "hora_fin", nullable = false, length = 10)
    private String horaFin;

    @Column(nullable = false)
    private Boolean disponible = true;
}
