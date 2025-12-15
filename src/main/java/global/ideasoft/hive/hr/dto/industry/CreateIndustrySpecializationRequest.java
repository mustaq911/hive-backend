package global.ideasoft.hive.hr.dto.industry;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateIndustrySpecializationRequest {
    @NotNull(message = "Industry ID is required")
    private Long industryId;

    @NotBlank(message = "Specialization code is required")
    private String code;

    @NotBlank(message = "Specialization name is required")
    private String name;
} 