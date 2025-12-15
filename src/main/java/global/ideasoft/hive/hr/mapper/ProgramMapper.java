package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.education.Program;
import global.ideasoft.hive.hr.dto.education.CreateProgramRequest;
import global.ideasoft.hive.hr.dto.education.ProgramDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProgramMapper {
    ProgramDTO toDTO(Program program);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "specializations", ignore = true)
    Program toEntity(CreateProgramRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "specializations", ignore = true)
    void updateEntityFromRequest(CreateProgramRequest request, @MappingTarget Program program);
} 