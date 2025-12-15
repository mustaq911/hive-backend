package global.ideasoft.hive.hr.dto.education;

import global.ideasoft.hive.hr.domain.education.Program;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateEducationRequest {
    @NotNull(message = "Program is required")
    private Program program;

    @NotBlank(message = "Institute is required")
    private String institute;

    @NotNull(message = "Specialization is required")
    private Long specializationId;

    @NotNull(message = "Commencement date is required")
    @PastOrPresent(message = "Commencement date must be in the past or present")
    private LocalDateTime commenced;

    private LocalDateTime graduated;
    private String documentId;
} 