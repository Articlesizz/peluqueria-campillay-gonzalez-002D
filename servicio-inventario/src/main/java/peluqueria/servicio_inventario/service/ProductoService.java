package peluqueria.servicio_inventario.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import peluqueria.servicio_inventario.model.Producto;
import peluqueria.servicio_inventario.repository.ProductoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public List<Producto> obtenerBajoStock() {
        return productoRepository.findProductosBajoStock();
    }

    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    public Optional<Producto> actualizar(Long id, Producto productoActualizado) {
        return productoRepository.findById(id)
                .map(p -> {
                    p.setNombre(productoActualizado.getNombre());
                    p.setDescripcion(productoActualizado.getDescripcion());
                    p.setCantidad(productoActualizado.getCantidad());
                    p.setUnidad(productoActualizado.getUnidad());
                    p.setStockMinimo(productoActualizado.getStockMinimo());
                    return productoRepository.save(p);
                });
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
