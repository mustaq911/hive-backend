package global.ideasoft.hive.hr.dto.employment;

import global.ideasoft.hive.hr.dto.industry.IndustryDTO;
import global.ideasoft.hive.hr.dto.industry.IndustrySpecializationDTO;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmploymentHistoryDTO {
    private Long id;
    private String placeOfWork;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String designation;
    private String spanOfControl;
    private String directReporting;
    private IndustryDTO industry;
    private IndustrySpecializationDTO specialization;
    private Long serviceLetterId;
    private Long employeeId;
} 