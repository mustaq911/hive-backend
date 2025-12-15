package global.ideasoft.hive.hr.dto.industry;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IndustryDTO {
    private Long id;
    private String code;
    private String name;
    private boolean active;
    private List<IndustrySpecializationDTO> specializations;
} 