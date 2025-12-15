package global.ideasoft.hive.hr.dto.industry;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IndustrySpecializationDTO {
    private Long id;
    private Long industryId;
    private String code;
    private String name;
    private boolean active;
} 