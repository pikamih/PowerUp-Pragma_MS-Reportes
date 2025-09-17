package co.com.pragma.usecase.approvedloanevent;

import co.com.pragma.model.approvedloanevent.ApprovedLoanEvent;
import co.com.pragma.model.approvedloanevent.gateways.ApprovedLoanEventRepository;
import co.com.pragma.model.report.Report;
import co.com.pragma.model.report.gateways.ReportRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Instant;

@RequiredArgsConstructor
public class ApprovedLoanEventUseCase {

    private final ReportRepository reportRepository;

    public Mono<Void> handleEvent(ApprovedLoanEvent event) {
        if (!"APROBADO".equalsIgnoreCase(event.getDecision())) {
            return Mono.empty(); // ignorar los no aprobados
        }

        return reportRepository.getReport()
                .defaultIfEmpty(
                        Report.builder()
                                .totalPrestamosAprobados(0)
                                .montoTotalPrestado(BigDecimal.ZERO)
                                .ultimaActualizacion(Instant.now())
                                .build()
                )
                .flatMap(report -> {
                    Report updated = report.toBuilder()
                            .totalPrestamosAprobados(report.getTotalPrestamosAprobados() + 1)
                            .montoTotalPrestado(report.getMontoTotalPrestado().add(event.getAmount()))
                            .ultimaActualizacion(Instant.now())
                            .build();
                    return reportRepository.saveReport(updated).then();
                });
    }
}
