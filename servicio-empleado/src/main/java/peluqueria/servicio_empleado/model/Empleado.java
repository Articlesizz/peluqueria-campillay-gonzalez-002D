package peluqueria.servicio_empleado.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "empleado")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 15)
    @Column(unique = true, nullable = false, length = 15)
    private String run;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nombres;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String apellidos;

    @Size(max = 20)
    @Column(length = 20)
    private String telefono;

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String cargo;

    @Size(max = 80)
    @Column(length = 80)
    private String especialidad;

    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, length = 30)
    private String estado;
}
