package co.com.pragma.api.dto.response;

import java.math.BigDecimal;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponseDTO {

    private long totalPrestamosAprobados;
    private BigDecimal montoTotalPrestado;
    private Instant ultimaActualizacion;
}
