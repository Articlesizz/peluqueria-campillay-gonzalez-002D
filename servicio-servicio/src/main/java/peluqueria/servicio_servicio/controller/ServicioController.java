package peluqueria.servicio_servicio.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import peluqueria.servicio_servicio.model.ServicioPeluqueria;
import peluqueria.servicio_servicio.service.ServicioPeluqueriaService;

@RestController
@RequestMapping("/servicios")
public class ServicioController {

    private final ServicioPeluqueriaService servicioPeluqueriaService;

    public ServicioController(ServicioPeluqueriaService servicioPeluqueriaService) {
        this.servicioPeluqueriaService = servicioPeluqueriaService;
    }

    @GetMapping
    public List<ServicioPeluqueria> obtenerTodos() {
        return servicioPeluqueriaService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioPeluqueria> obtenerPorId(@PathVariable Long id) {
        return servicioPeluqueriaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServicioPeluqueria> crear(@Valid @RequestBody ServicioPeluqueria servicio) {
        return ResponseEntity.ok(servicioPeluqueriaService.crear(servicio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioPeluqueria> actualizar(@PathVariable Long id,
            @Valid @RequestBody ServicioPeluqueria servicio) {
        return servicioPeluqueriaService.actualizar(id, servicio)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicioPeluqueriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
