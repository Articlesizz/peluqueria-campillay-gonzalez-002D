package peluqueria.servicio_cliente.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import peluqueria.servicio_cliente.model.Cliente;
import peluqueria.servicio_cliente.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> obtenerPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente crear(Cliente cliente) {
        if (cliente.getFichaCliente() != null) {
            cliente.getFichaCliente().setCliente(cliente);
        }
        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> actualizar(Long id, Cliente clienteActualizado) {

        return clienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setRun(clienteActualizado.getRun());
                    cliente.setNombres(clienteActualizado.getNombres());
                    cliente.setApellidos(clienteActualizado.getApellidos());
                    cliente.setTelefono(clienteActualizado.getTelefono());
                    cliente.setTipoCliente(clienteActualizado.getTipoCliente());
                    cliente.setFichaCliente(clienteActualizado.getFichaCliente());
                    if (cliente.getFichaCliente() != null) {
                        cliente.getFichaCliente().setCliente(cliente);
                    }

                    return clienteRepository.save(cliente);
                });
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}
