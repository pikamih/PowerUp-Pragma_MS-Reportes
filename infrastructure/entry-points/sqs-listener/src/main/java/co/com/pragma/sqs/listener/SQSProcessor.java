package co.com.pragma.sqs.listener;

import co.com.pragma.model.approvedloanevent.ApprovedLoanEvent;
import co.com.pragma.model.report.Report;
import co.com.pragma.usecase.report.ReportUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class SQSProcessor implements Function<Message, Mono<Void>> {

    private final ReportUseCase reportUseCase;
    private final ObjectMapper objectMapper; // para mapear JSON a ApprovedLoanEvent

    @Override
    public Mono<Void> apply(Message message) {
        try {
            // 1. Convertimos el JSON recibido en ApprovedLoanEvent
            ApprovedLoanEvent event = objectMapper.readValue(message.body(), ApprovedLoanEvent.class);

            // 2. Solo contamos eventos con decision "APROBADO"
            if (!"APROBADO".equalsIgnoreCase(event.getDecision())) {
                return Mono.empty();
            }

            // 3. Obtenemos el reporte actual y actualizamos los valores
            return reportUseCase.getReport()
                    .defaultIfEmpty(new Report("GLOBAL", 0, BigDecimal.ZERO, Instant.now()))
                    .flatMap(report -> {
                        // Evitamos NPE usando valores por defecto
                        long prestamos = report.getTotalPrestamosAprobados();

                        BigDecimal monto = report.getMontoTotalPrestado() != null
                                ? report.getMontoTotalPrestado() : BigDecimal.ZERO;

                        BigDecimal amount = event.getAmount() != null
                                ? event.getAmount() : BigDecimal.ZERO;

                        // Actualizamos
                        report.setId("GLOBAL");
                        report.setTotalPrestamosAprobados(prestamos + 1);
                        report.setMontoTotalPrestado(monto.add(amount));
                        report.setUltimaActualizacion(Instant.now());

                        // 4. Guardamos el reporte actualizado en DynamoDB
                        return reportUseCase.saveReport(report);
                    })
                    .then(); // convertimos a Mono<Void>
        } catch (Exception e) {
            e.printStackTrace();
            return Mono.empty();
        }
    }

}
