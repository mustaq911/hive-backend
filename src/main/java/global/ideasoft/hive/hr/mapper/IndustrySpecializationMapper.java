package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.industry.IndustrySpecialization;
import global.ideasoft.hive.hr.dto.industry.CreateIndustrySpecializationRequest;
import global.ideasoft.hive.hr.dto.industry.IndustrySpecializationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface IndustrySpecializationMapper {

    @Mapping(source = "industry.id", target = "industryId")
    IndustrySpecializationDTO toDTO(IndustrySpecialization specialization);

    @Mapping(target = "industry", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    IndustrySpecialization toEntity(CreateIndustrySpecializationRequest request);

    @Mapping(target = "industry", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(CreateIndustrySpecializationRequest request, @MappingTarget IndustrySpecialization specialization);
}