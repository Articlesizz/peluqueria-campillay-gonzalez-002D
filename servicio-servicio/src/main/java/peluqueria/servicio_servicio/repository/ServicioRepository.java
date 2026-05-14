package peluqueria.servicio_servicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import peluqueria.servicio_servicio.model.ServicioPeluqueria;

@Repository
public interface ServicioRepository extends JpaRepository<ServicioPeluqueria, Long> {
}
