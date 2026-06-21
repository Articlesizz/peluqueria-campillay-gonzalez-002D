package peluqueria.servicio_horario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import peluqueria.servicio_horario.model.Horario;
import peluqueria.servicio_horario.service.HorarioService;

import java.util.List;

@RestController
@RequestMapping("/horarios")
@Tag(name = "Horarios", description = "Gestion de horarios de empleados por dia de la semana")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @GetMapping
    @Operation(summary = "Obtener todos los horarios")
    public List<Horario> obtenerTodos() {
        return horarioService.obtenerTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener horario por ID")
    public ResponseEntity<Horario> obtenerPorId(@PathVariable Long id) {
        return horarioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/empleado/{empleadoId}")
    @Operation(summary = "Obtener horarios de un empleado especifico")
    public List<Horario> obtenerPorEmpleado(@PathVariable Long empleadoId) {
        return horarioService.obtenerPorEmpleado(empleadoId);
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Obtener todos los horarios disponibles")
    public List<Horario> obtenerDisponibles() {
        return horarioService.obtenerDisponibles();
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo horario")
    public ResponseEntity<Horario> crear(@Valid @RequestBody Horario horario) {
        return ResponseEntity.ok(horarioService.crear(horario));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar horario existente")
    public ResponseEntity<Horario> actualizar(@PathVariable Long id, @Valid @RequestBody Horario horario) {
        return horarioService.actualizar(id, horario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar horario por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        horarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
