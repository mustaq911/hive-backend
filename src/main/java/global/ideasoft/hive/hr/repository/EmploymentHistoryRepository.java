package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.employee.EmploymentHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmploymentHistoryRepository extends JpaRepository<EmploymentHistory, Long> {
    List<EmploymentHistory> findByEmployeeId(Long employeeId);
    Page<EmploymentHistory> findByEmployeeId(Long employeeId, Pageable pageable);
} 