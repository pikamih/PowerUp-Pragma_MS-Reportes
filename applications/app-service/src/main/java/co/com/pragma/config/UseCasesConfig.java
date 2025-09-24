package co.com.pragma.config;

import co.com.pragma.model.report.gateways.ReportRepository;
import co.com.pragma.usecase.approvedloanevent.ApprovedLoanEventUseCase;
import co.com.pragma.usecase.report.ReportUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "co.com.pragma.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {

        private final ReportRepository reportRepository;

    public UseCasesConfig(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }


    @Bean
    public ApprovedLoanEventUseCase loanEventUseCase(){
            return new ApprovedLoanEventUseCase(reportRepository);
    }

        @Bean
        public ReportUseCase reportUseCase(){
                return new ReportUseCase(reportRepository);
        }

}
