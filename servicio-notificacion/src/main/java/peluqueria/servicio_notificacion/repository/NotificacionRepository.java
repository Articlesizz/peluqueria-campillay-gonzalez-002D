package peluqueria.servicio_notificacion.repository;

import peluqueria.servicio_notificacion.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
    List<Notificacion> findByReservaId(Long reservaId);
    List<Notificacion> findByEnviadaFalse();
}
