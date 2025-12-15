package global.ideasoft.hive.hr.dto.employee;

import global.ideasoft.hive.hr.domain.employee.BloodGroup;
import global.ideasoft.hive.hr.domain.employee.Gender;
import global.ideasoft.hive.hr.domain.employee.MaritalStatus;
import global.ideasoft.hive.hr.domain.employee.Religion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long id;
    private String title;
    private String firstName;
    private String surname;
    private String fullName;
    private Gender gender;
    private LocalDate dateOfBirth;
    private String cityOfBirth;
    private String countryOfBirth;
    private MaritalStatus maritalStatus;
    private Religion religion;
    private String nationality;
    private BloodGroup bloodGroup;
    private IdentificationDTO identification;
} 