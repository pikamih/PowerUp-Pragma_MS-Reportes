package co.com.pragma.model.approvedloanevent.gateways;

import co.com.pragma.model.approvedloanevent.ApprovedLoanEvent;
import reactor.core.publisher.Mono;

public interface ApprovedLoanEventRepository {

    Mono<Void> eventProcessor(ApprovedLoanEvent event);
}
