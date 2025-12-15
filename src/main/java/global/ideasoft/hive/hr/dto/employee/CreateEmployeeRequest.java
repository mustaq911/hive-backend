package global.ideasoft.hive.hr.dto.employee;

import global.ideasoft.hive.hr.domain.employee.BloodGroup;
import global.ideasoft.hive.hr.domain.employee.Gender;
import global.ideasoft.hive.hr.domain.employee.MaritalStatus;
import global.ideasoft.hive.hr.domain.employee.Religion;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateEmployeeRequest {
    private String title;
    
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Surname is required")
    private String surname;
    
    private Gender gender;
    
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;
    
    private String cityOfBirth;
    private String countryOfBirth;
    private MaritalStatus maritalStatus;
    private Religion religion;
    private String nationality;
    private BloodGroup bloodGroup;
    
    @Valid
    private IdentificationDTO identification;
} 