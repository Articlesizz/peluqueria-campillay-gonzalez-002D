package peluqueria.servicio_gestion.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reserva")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "fecha_reserva", nullable = false)
    private LocalDate fechaReserva;

    @NotBlank
    @Size(max = 10)
    @Column(name = "hora_reserva", nullable = false, length = 10)
    private String horaReserva;

    @NotBlank
    @Size(max = 30)
    @Column(name = "estado_reserva", nullable = false, length = 30)
    private String estadoReserva;

    @NotNull
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @NotNull
    @Column(name = "empleado_id", nullable = false)
    private Long empleadoId;

    @NotNull
    @Column(name = "servicio_id", nullable = false)
    private Long servicioId;

    @Column(name = "pago_id")
    private Long pagoId;

    @Size(max = 255)
    @Column(length = 255)
    private String observaciones;
}
