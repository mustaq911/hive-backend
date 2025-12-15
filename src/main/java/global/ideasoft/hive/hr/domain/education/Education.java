package global.ideasoft.hive.hr.domain.education;

import global.ideasoft.hive.hr.domain.base.BaseEntity;
import global.ideasoft.hive.hr.domain.employee.Employee;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "hv_employee_education")
@Getter
@Setter
@NoArgsConstructor
public class Education extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id", nullable = false)
    private Program program;

    @Column(name = "specialization_id")
    private Long specializationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "specialization_id", nullable = false, insertable = false, updatable = false)
    private Specialization specialization;

    @Column(nullable = false, length = 200)
    private String institute;

    @Column(nullable = false)
    private LocalDateTime commenced;

    @Column
    private LocalDateTime graduated;

    @Column(name = "document_id", length = 100)
    private String documentId;
} 