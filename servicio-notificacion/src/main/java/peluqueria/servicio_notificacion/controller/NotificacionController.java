package peluqueria.servicio_notificacion.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import peluqueria.servicio_notificacion.model.Notificacion;
import peluqueria.servicio_notificacion.service.NotificacionService;

import java.util.List;

@RestController
@RequestMapping("/notificaciones")
@Tag(name = "Notificaciones", description = "Registro y gestion de notificaciones de reservas")
public class NotificacionController {

    @Autowired
    private NotificacionService notificacionService;

    @GetMapping
    @Operation(summary = "Obtener todas las notificaciones")
    public List<Notificacion> obtenerTodas() {
        return notificacionService.obtenerTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener notificacion por ID")
    public ResponseEntity<Notificacion> obtenerPorId(@PathVariable Long id) {
        return notificacionService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reserva/{reservaId}")
    @Operation(summary = "Obtener notificaciones de una reserva especifica")
    public List<Notificacion> obtenerPorReserva(@PathVariable Long reservaId) {
        return notificacionService.obtenerPorReserva(reservaId);
    }

    @GetMapping("/pendientes")
    @Operation(summary = "Obtener notificaciones pendientes de envio")
    public List<Notificacion> obtenerPendientes() {
        return notificacionService.obtenerPendientes();
    }

    @PostMapping
    @Operation(summary = "Crear una nueva notificacion")
    public ResponseEntity<Notificacion> crear(@Valid @RequestBody Notificacion notificacion) {
        return ResponseEntity.ok(notificacionService.crear(notificacion));
    }

    @PatchMapping("/{id}/enviar")
    @Operation(summary = "Marcar notificacion como enviada")
    public ResponseEntity<Notificacion> marcarComoEnviada(@PathVariable Long id) {
        return notificacionService.marcarComoEnviada(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar notificacion existente")
    public ResponseEntity<Notificacion> actualizar(@PathVariable Long id, @Valid @RequestBody Notificacion notificacion) {
        return notificacionService.actualizar(id, notificacion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar notificacion por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        notificacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
