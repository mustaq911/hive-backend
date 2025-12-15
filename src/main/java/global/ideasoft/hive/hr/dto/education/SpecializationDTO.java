package global.ideasoft.hive.hr.dto.education;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpecializationDTO {
    private Long id;
    private Long programId;
    private String code;
    private String name;
    private String description;
    private boolean active;
} 