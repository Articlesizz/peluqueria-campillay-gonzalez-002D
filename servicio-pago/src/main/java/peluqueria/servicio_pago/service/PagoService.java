package peluqueria.servicio_pago.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import peluqueria.servicio_pago.model.Pago;
import peluqueria.servicio_pago.repository.PagoRepository;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    public List<Pago> obtenerTodos() {
        return pagoRepository.findAll();
    }

    public Optional<Pago> obtenerPorId(Long id) {
        return pagoRepository.findById(id);
    }

    public Pago crear(Pago pago) {
        return pagoRepository.save(pago);
    }

    public Optional<Pago> actualizar(Long id, Pago pagoActualizado) {
        return pagoRepository.findById(id)
                .map(pago -> {
                    pago.setFechaPago(pagoActualizado.getFechaPago());
                    pago.setMonto(pagoActualizado.getMonto());
                    pago.setMetodoPago(pagoActualizado.getMetodoPago());
                    pago.setEstadoPago(pagoActualizado.getEstadoPago());
                    pago.setReferencia(pagoActualizado.getReferencia());
                    return pagoRepository.save(pago);
                });
    }

    public void eliminar(Long id) {
        pagoRepository.deleteById(id);
    }
}
