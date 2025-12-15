package global.ideasoft.hive.hr.dto.employee.document;

import global.ideasoft.hive.hr.domain.employee.DocumentRequirement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateEmployeeDocumentRequest {
    @NotBlank(message = "Document name is required")
    private String name;
    
    @NotNull(message = "Document requirement is required")
    private DocumentRequirement requirement;
    
    @NotNull(message = "Document reference is required")
    private UUID documentRef;
    
    private String remarks;
} 