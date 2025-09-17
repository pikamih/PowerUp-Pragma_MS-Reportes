package co.com.pragma.model.approvedloanevent;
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
public class ApprovedLoanEvent {

    private String loanId;
    private String decision; // APROBADO | RECHAZADO | REVISION MANUAL
    private BigDecimal amount;

}
