package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.employee.EmployeeDocument;
import global.ideasoft.hive.hr.dto.employee.document.CreateEmployeeDocumentRequest;
import global.ideasoft.hive.hr.dto.employee.document.EmployeeDocumentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EmployeeDocumentMapper {
    EmployeeDocumentDTO toDTO(EmployeeDocument document);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    EmployeeDocument toEntity(CreateEmployeeDocumentRequest request);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    void updateEntityFromRequest(CreateEmployeeDocumentRequest request, @MappingTarget EmployeeDocument document);
} 