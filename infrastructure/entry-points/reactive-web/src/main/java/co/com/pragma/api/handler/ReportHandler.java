package co.com.pragma.api.handler;

import co.com.pragma.api.mapper.ReportWebMapper;
import co.com.pragma.usecase.report.ReportUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ReportHandler {

    private final ReportUseCase reportUseCase;
    private final ReportWebMapper reportWebMapper;

    public Mono<ServerResponse> getReport(ServerRequest request) {
        return reportUseCase.getReport()
                .map(reportWebMapper::toResponse)
                .flatMap(dto -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(dto))
                .switchIfEmpty(ServerResponse.noContent().build());
    }
}
