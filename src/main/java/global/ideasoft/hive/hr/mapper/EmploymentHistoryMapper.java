package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.employee.EmploymentHistory;
import global.ideasoft.hive.hr.dto.employment.CreateEmploymentHistoryRequest;
import global.ideasoft.hive.hr.dto.employment.EmploymentHistoryDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", 
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {IndustryMapper.class, IndustrySpecializationMapper.class})
public interface EmploymentHistoryMapper {
    
    @Mapping(target = "employeeId", source = "employee.id")
    EmploymentHistoryDTO toDTO(EmploymentHistory employmentHistory);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "industry", ignore = true)
    @Mapping(target = "specialization", ignore = true)
    @Mapping(target = "serviceLetter", ignore = true)
    EmploymentHistory toEntity(CreateEmploymentHistoryRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "industry", ignore = true)
    @Mapping(target = "specialization", ignore = true)
    @Mapping(target = "serviceLetter", ignore = true)
    void updateEntityFromRequest(CreateEmploymentHistoryRequest request, @MappingTarget EmploymentHistory employmentHistory);
} 