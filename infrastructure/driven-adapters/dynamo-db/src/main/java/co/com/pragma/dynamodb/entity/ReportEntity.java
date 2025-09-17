package co.com.pragma.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamoDbBean
public class ReportEntity {

    private String id; // clave de partición
    private long totalPrestamosAprobados;
    private BigDecimal montoTotalPrestado;
    private Instant ultimaActualizacion;

    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }
}