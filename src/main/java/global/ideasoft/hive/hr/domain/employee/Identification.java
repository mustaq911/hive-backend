package global.ideasoft.hive.hr.domain.employee;

import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import java.time.LocalDate;

@Embeddable
@Getter
@Setter
public class Identification {
    @Column(name = "nic", length = 50)
    private String nic;
    
    @Column(name = "passport", length = 50)
    private String passport;
    
    @Column(name = "passport_expiry_date")
    private LocalDate passportExpiryDate;
} 