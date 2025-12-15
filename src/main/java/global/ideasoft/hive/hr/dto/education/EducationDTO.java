package global.ideasoft.hive.hr.dto.education;

import global.ideasoft.hive.hr.domain.education.Program;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EducationDTO {
    private Long id;
    private Program program;
    private String institute;
    private String specialization;
    private LocalDateTime commenced;
    private LocalDateTime graduated;
    private String documentId;
} 