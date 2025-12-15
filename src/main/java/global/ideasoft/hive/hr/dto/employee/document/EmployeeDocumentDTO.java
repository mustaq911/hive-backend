package global.ideasoft.hive.hr.dto.employee.document;

import global.ideasoft.hive.hr.domain.employee.DocumentRequirement;
import lombok.Data;

import java.util.UUID;

@Data
public class EmployeeDocumentDTO {
    private Long id;
    private String name;
    private DocumentRequirement requirement;
    private UUID documentRef;
    private String remarks;
} 