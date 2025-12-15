package global.ideasoft.hive.hr.dto.industry;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateIndustryRequest {
    @NotBlank(message = "Industry code is required")
    private String code;

    @NotBlank(message = "Industry name is required")
    private String name;
} 