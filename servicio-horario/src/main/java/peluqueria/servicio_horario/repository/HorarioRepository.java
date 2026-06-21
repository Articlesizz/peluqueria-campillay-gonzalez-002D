package peluqueria.servicio_horario.repository;

import peluqueria.servicio_horario.model.Horario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HorarioRepository extends JpaRepository<Horario, Long> {
    List<Horario> findByEmpleadoId(Long empleadoId);
    List<Horario> findByDisponibleTrue();
}
