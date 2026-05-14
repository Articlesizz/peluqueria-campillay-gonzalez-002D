package peluqueria.servicio_empleado.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import peluqueria.servicio_empleado.model.Empleado;
import peluqueria.servicio_empleado.repository.EmpleadoRepository;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> obtenerTodos() {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> obtenerPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    public Empleado crear(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    public Optional<Empleado> actualizar(Long id, Empleado empleadoActualizado) {
        return empleadoRepository.findById(id)
                .map(empleado -> {
                    empleado.setRun(empleadoActualizado.getRun());
                    empleado.setNombres(empleadoActualizado.getNombres());
                    empleado.setApellidos(empleadoActualizado.getApellidos());
                    empleado.setTelefono(empleadoActualizado.getTelefono());
                    empleado.setCargo(empleadoActualizado.getCargo());
                    empleado.setEspecialidad(empleadoActualizado.getEspecialidad());
                    empleado.setEstado(empleadoActualizado.getEstado());
                    return empleadoRepository.save(empleado);
                });
    }

    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }
}
