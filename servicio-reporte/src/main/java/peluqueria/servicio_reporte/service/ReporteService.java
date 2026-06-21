package peluqueria.servicio_reporte.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import peluqueria.servicio_reporte.dto.ResumenReporteResponse;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    private static final String URL_RESERVAS = "http://localhost:8084/reservas";
    private static final String URL_PAGOS    = "http://localhost:8085/pagos";

    @SuppressWarnings("unchecked")
    public ResumenReporteResponse obtenerResumen() {
        List<Map<String, Object>> reservas = obtenerLista(URL_RESERVAS);
        List<Map<String, Object>> pagos    = obtenerLista(URL_PAGOS);

        long totalReservas       = reservas.size();
        long confirmadas = reservas.stream()
                .filter(r -> "CONFIRMADA".equalsIgnoreCase((String) r.get("estadoReserva")))
                .count();
        long canceladas = reservas.stream()
                .filter(r -> "CANCELADA".equalsIgnoreCase((String) r.get("estadoReserva")))
                .count();

        long totalPagos = pagos.size();
        BigDecimal ingresoTotal = pagos.stream()
                .filter(p -> "PAGADO".equalsIgnoreCase((String) p.get("estadoPago")))
                .map(p -> {
                    Object monto = p.get("monto");
                    if (monto instanceof Number n) return BigDecimal.valueOf(n.doubleValue());
                    return BigDecimal.ZERO;
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new ResumenReporteResponse(
                totalReservas, confirmadas, canceladas, totalPagos, ingresoTotal, "General");
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> obtenerLista(String url) {
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(url)
                    .retrieve()
                    .bodyToFlux(Map.class)
                    .map(m -> (Map<String, Object>) m)
                    .collectList()
                    .block();
        } catch (Exception e) {
            return List.of();
        }
    }
}
