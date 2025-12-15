package global.ideasoft.hive.hr.domain.employee;

import global.ideasoft.hive.hr.domain.base.BaseEntity;
import global.ideasoft.hive.hr.domain.industry.Industry;
import global.ideasoft.hive.hr.domain.industry.IndustrySpecialization;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "hv_employment_history")
@Getter
@Setter
@NoArgsConstructor
public class EmploymentHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "place_of_work", nullable = false, length = 255)
    private String placeOfWork;

    @Column(name = "from_date", nullable = false)
    private LocalDate fromDate;

    @Column(name = "to_date")
    private LocalDate toDate;

    @Column(nullable = false, length = 100)
    private String designation;

    @Column(name = "span_of_control", length = 100)
    private String spanOfControl;

    @Column(name = "direct_reporting", length = 100)
    private String directReporting;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "industry_id")
    private Industry industry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "specialization_id")
    private IndustrySpecialization specialization;

    @Column(name = "service_letter_id")
    private Integer serviceLetter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
} 