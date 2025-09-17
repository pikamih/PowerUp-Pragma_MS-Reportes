package co.com.pragma.model.report;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Report {

    private String id;
    private long totalPrestamosAprobados;
    private BigDecimal montoTotalPrestado;
    private Instant ultimaActualizacion;
}
