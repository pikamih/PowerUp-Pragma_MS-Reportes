package co.com.pragma.api.controller;


import co.com.pragma.api.dto.response.ReportResponseDTO;
import co.com.pragma.api.mapper.ReportWebMapper;
import co.com.pragma.usecase.report.ReportUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportUseCase reportUseCase;
    private final ReportWebMapper reportWebMapper;

    @GetMapping
    @Operation(
            summary = "Obtener reporte de préstamos",
            description = "Devuelve la cantidad total de préstamos aprobados, el monto total prestado y la última fecha de actualización.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Reporte obtenido correctamente",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ReportResponseDTO.class)
                            )
                    ),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
            }
    )
    public Mono<ResponseEntity<ReportResponseDTO>> getReport(){
        return reportUseCase.getReport()
                .map(reportWebMapper::toResponse)
                .map(ResponseEntity::ok);
    }

}
