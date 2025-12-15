package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.education.Education;
import global.ideasoft.hive.hr.domain.employee.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationRepository extends JpaRepository<Education, Long> {
    List<Education> findByEmployee(Employee employee);
    Page<Education> findByEmployee(Employee employee, Pageable pageable);
    void deleteByEmployee(Employee employee);
} 