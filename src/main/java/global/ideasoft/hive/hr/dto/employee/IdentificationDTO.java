package global.ideasoft.hive.hr.dto.employee;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IdentificationDTO {
    private String nic;
    private String passport;
    private LocalDate passportExpiryDate;
} 