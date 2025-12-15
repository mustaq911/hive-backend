package global.ideasoft.hive.hr.dto.education;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgramDTO {
    private Long id;
    private String code;
    private String name;
    private String description;
    private boolean active;
    private List<SpecializationDTO> specializations;
} 