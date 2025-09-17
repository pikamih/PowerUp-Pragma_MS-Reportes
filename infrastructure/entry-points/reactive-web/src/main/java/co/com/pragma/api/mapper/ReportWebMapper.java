package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.response.ReportResponseDTO;
import co.com.pragma.model.report.Report;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReportWebMapper {

    ReportResponseDTO toResponse(Report report);

    @Mapping(target = "id", ignore = true)
    Report toDomain(ReportResponseDTO responseDTO);

}
