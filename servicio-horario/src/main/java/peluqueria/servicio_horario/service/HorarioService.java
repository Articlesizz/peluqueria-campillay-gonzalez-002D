package peluqueria.servicio_horario.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import peluqueria.servicio_horario.model.Horario;
import peluqueria.servicio_horario.repository.HorarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class HorarioService {

    @Autowired
    private HorarioRepository horarioRepository;

    public List<Horario> obtenerTodos() {
        return horarioRepository.findAll();
    }

    public Optional<Horario> obtenerPorId(Long id) {
        return horarioRepository.findById(id);
    }

    public List<Horario> obtenerPorEmpleado(Long empleadoId) {
        return horarioRepository.findByEmpleadoId(empleadoId);
    }

    public List<Horario> obtenerDisponibles() {
        return horarioRepository.findByDisponibleTrue();
    }

    public Horario crear(Horario horario) {
        return horarioRepository.save(horario);
    }

    public Optional<Horario> actualizar(Long id, Horario horarioActualizado) {
        return horarioRepository.findById(id)
                .map(h -> {
                    h.setEmpleadoId(horarioActualizado.getEmpleadoId());
                    h.setDiaSemana(horarioActualizado.getDiaSemana());
                    h.setHoraInicio(horarioActualizado.getHoraInicio());
                    h.setHoraFin(horarioActualizado.getHoraFin());
                    h.setDisponible(horarioActualizado.getDisponible());
                    return horarioRepository.save(h);
                });
    }

    public void eliminar(Long id) {
        horarioRepository.deleteById(id);
    }
}
