package global.ideasoft.hive.hr.dto.employment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateEmploymentHistoryRequest {
    @NotBlank(message = "Place of work is required")
    private String placeOfWork;

    @NotNull(message = "From date is required")
    private LocalDate fromDate;

    private LocalDate toDate;

    @NotBlank(message = "Designation is required")
    private String designation;

    private String spanOfControl;
    private String directReporting;
    private Long industryId;
    private Long specializationId;
    private Long serviceLetterId;
} 