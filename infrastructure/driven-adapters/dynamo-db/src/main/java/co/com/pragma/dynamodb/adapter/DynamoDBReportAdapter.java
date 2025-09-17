package co.com.pragma.dynamodb.adapter;

import co.com.pragma.dynamodb.entity.ReportEntity;
import co.com.pragma.dynamodb.helper.TemplateAdapterOperations;
import co.com.pragma.model.report.Report;
import co.com.pragma.model.report.gateways.ReportRepository;
import lombok.extern.slf4j.Slf4j;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;

@Slf4j
@Repository
public class DynamoDBReportAdapter
        extends TemplateAdapterOperations<Report, String, ReportEntity>
        implements ReportRepository {

    public DynamoDBReportAdapter(DynamoDbEnhancedAsyncClient connectionFactory,
                                 ObjectMapper mapper) {
        super(
                connectionFactory,
                mapper,
                d -> mapper.mapBuilder(d, Report.ReportBuilder.class).build(),
                "ReportTable", // nombre real de la tabla en DynamoDB
                new String[]{}       // null porque no usas índices secundarios
        );
    }

    @Override
    public Mono<Report> getReport() {
        log.info("Consultando reporte global en DynamoDB...");
        // usas la clave fija "REPORT_GLOBAL"
        return this.getById("GLOBAL");
    }


    @Override
    public Mono<Report> saveReport(Report report) {
        log.info("Guardando reporte global en DynamoDB...");
        return this.save(report);
    }
}
