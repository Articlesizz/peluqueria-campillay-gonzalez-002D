package peluqueria.servicio_servicio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import peluqueria.servicio_servicio.model.ServicioPeluqueria;
import peluqueria.servicio_servicio.repository.ServicioRepository;

@Service
public class ServicioPeluqueriaService {

    @Autowired
    private ServicioRepository servicioRepository;

    public List<ServicioPeluqueria> obtenerTodos() {
        return servicioRepository.findAll();
    }

    public Optional<ServicioPeluqueria> obtenerPorId(Long id) {
        return servicioRepository.findById(id);
    }

    public ServicioPeluqueria crear(ServicioPeluqueria servicio) {
        return servicioRepository.save(servicio);
    }

    public Optional<ServicioPeluqueria> actualizar(Long id, ServicioPeluqueria servicioActualizado) {
        return servicioRepository.findById(id)
                .map(servicio -> {
                    servicio.setNombre(servicioActualizado.getNombre());
                    servicio.setDescripcion(servicioActualizado.getDescripcion());
                    servicio.setPrecio(servicioActualizado.getPrecio());
                    servicio.setDuracionMinutos(servicioActualizado.getDuracionMinutos());
                    servicio.setEstado(servicioActualizado.getEstado());
                    return servicioRepository.save(servicio);
                });
    }

    public void eliminar(Long id) {
        servicioRepository.deleteById(id);
    }
}
