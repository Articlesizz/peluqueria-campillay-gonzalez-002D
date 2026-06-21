package peluqueria.servicio_reporte.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import peluqueria.servicio_reporte.dto.ResumenReporteResponse;
import peluqueria.servicio_reporte.service.ReporteService;

@RestController
@RequestMapping("/reportes")
@Tag(name = "Reportes", description = "Estadisticas y reportes del sistema de peluqueria")
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    @GetMapping("/resumen")
    @Operation(summary = "Obtener resumen general: total reservas, pagos e ingresos")
    public ResponseEntity<ResumenReporteResponse> obtenerResumen() {
        return ResponseEntity.ok(reporteService.obtenerResumen());
    }
}
