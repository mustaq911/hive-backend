package global.ideasoft.hive.hr.mapper;

import global.ideasoft.hive.hr.domain.employee.Employee;
import global.ideasoft.hive.hr.domain.employee.Identification;
import global.ideasoft.hive.hr.dto.employee.CreateEmployeeRequest;
import global.ideasoft.hive.hr.dto.employee.EmployeeDTO;
import global.ideasoft.hive.hr.dto.employee.IdentificationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {})
public interface EmployeeMapper {

    @Mapping(target = "fullName", expression = "java(employee.getFirstName() + \" \" + employee.getSurname())")
    EmployeeDTO toDTO(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fullName", expression = "java(request.getFirstName() + \" \" + request.getSurname())")
    Employee toEntity(CreateEmployeeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fullName", expression = "java(request.getFirstName() + \" \" + request.getSurname())")
    void updateEntityFromRequest(CreateEmployeeRequest request, @MappingTarget Employee employee);

    IdentificationDTO toIdentificationDTO(Identification identification);
    Identification toIdentificationEntity(IdentificationDTO dto);
}