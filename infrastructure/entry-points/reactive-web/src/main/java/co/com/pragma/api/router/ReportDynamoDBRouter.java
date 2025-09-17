package co.com.pragma.api.router;

import co.com.pragma.api.handler.ReportHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ReportDynamoDBRouter {

    @Bean
    public RouterFunction<ServerResponse> reportRouter(ReportHandler handler) {
        return route(GET("/api/v1/reports"), handler::getReport);
    }

}
