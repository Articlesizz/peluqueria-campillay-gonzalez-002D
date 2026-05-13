package peluqueria.servicio_cliente.model;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String run;
    private String nombres;
    private String apellidos;
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "tipo_cliente_id")
    private TipoCliente tipoCliente ;

    @OneToOne(mappedBy = "cliente" , cascade = CascadeType.ALL)
    private FichaCliente fichaCliente;
}

