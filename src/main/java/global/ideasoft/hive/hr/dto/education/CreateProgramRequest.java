package global.ideasoft.hive.hr.dto.education;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProgramRequest {
    @NotBlank(message = "Program code is required")
    private String code;

    @NotBlank(message = "Program name is required")
    private String name;

    private String description;
} 