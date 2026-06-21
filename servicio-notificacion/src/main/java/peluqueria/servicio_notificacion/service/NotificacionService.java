package peluqueria.servicio_notificacion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import peluqueria.servicio_notificacion.model.Notificacion;
import peluqueria.servicio_notificacion.repository.NotificacionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    public List<Notificacion> obtenerTodas() {
        return notificacionRepository.findAll();
    }

    public Optional<Notificacion> obtenerPorId(Long id) {
        return notificacionRepository.findById(id);
    }

    public List<Notificacion> obtenerPorReserva(Long reservaId) {
        return notificacionRepository.findByReservaId(reservaId);
    }

    public List<Notificacion> obtenerPendientes() {
        return notificacionRepository.findByEnviadaFalse();
    }

    public Notificacion crear(Notificacion notificacion) {
        return notificacionRepository.save(notificacion);
    }

    public Optional<Notificacion> marcarComoEnviada(Long id) {
        return notificacionRepository.findById(id)
                .map(n -> {
                    n.setEnviada(true);
                    return notificacionRepository.save(n);
                });
    }

    public Optional<Notificacion> actualizar(Long id, Notificacion notificacionActualizada) {
        return notificacionRepository.findById(id)
                .map(n -> {
                    n.setReservaId(notificacionActualizada.getReservaId());
                    n.setTipo(notificacionActualizada.getTipo());
                    n.setMensaje(notificacionActualizada.getMensaje());
                    n.setFechaEnvio(notificacionActualizada.getFechaEnvio());
                    n.setEnviada(notificacionActualizada.getEnviada());
                    return notificacionRepository.save(n);
                });
    }

    public void eliminar(Long id) {
        notificacionRepository.deleteById(id);
    }
}
