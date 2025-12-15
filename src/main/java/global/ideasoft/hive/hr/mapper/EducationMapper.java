package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.education.Education;
import global.ideasoft.hive.hr.dto.education.CreateEducationRequest;
import global.ideasoft.hive.hr.dto.education.EducationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EducationMapper {

    @Mapping(target = "specialization", source = "specialization.name")
    EducationDTO toDTO(Education education);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    Education toEntity(CreateEducationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    void updateEntityFromRequest(CreateEducationRequest request, @MappingTarget Education education);
} 