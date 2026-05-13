package peluqueria.servicio_cliente.model;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class FichaCliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String observaciones;
    @OneToOne
    @JoinColumn(name = "cliente_id")
    @JsonIgnore // OBLIGATORIO
    private Cliente cliente;
}
