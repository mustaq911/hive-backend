package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.industry.Industry;
import global.ideasoft.hive.hr.dto.industry.CreateIndustryRequest;
import global.ideasoft.hive.hr.dto.industry.IndustryDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {IndustrySpecializationMapper.class})
public interface IndustryMapper {

    IndustryDTO toDTO(Industry industry);

    Industry toEntity(CreateIndustryRequest request);

    void updateEntityFromRequest(CreateIndustryRequest request, @MappingTarget Industry industry);
}