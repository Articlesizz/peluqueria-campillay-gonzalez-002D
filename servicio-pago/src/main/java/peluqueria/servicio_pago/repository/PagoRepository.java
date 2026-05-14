package peluqueria.servicio_pago.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import peluqueria.servicio_pago.model.Pago;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
}
