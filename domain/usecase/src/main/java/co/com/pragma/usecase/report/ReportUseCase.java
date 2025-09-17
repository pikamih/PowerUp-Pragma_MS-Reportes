package co.com.pragma.usecase.report;

import co.com.pragma.model.report.Report;
import co.com.pragma.model.report.gateways.ReportRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ReportUseCase {

    private final ReportRepository reportRepository;

    public Mono<Report> getReport() {
        return reportRepository.getReport();
    }

    public Mono<Report> saveReport(Report report) {
        return reportRepository.saveReport(report); // este método debe existir en tu adapter
    }
}

