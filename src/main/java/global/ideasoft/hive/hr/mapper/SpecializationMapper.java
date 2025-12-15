package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.education.Specialization;
import global.ideasoft.hive.hr.dto.education.CreateSpecializationRequest;
import global.ideasoft.hive.hr.dto.education.SpecializationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SpecializationMapper {
    SpecializationDTO toDTO(Specialization specialization);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "program", ignore = true)
    Specialization toEntity(CreateSpecializationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "program", ignore = true)
    void updateEntityFromRequest(CreateSpecializationRequest request, @MappingTarget Specialization specialization);
} 