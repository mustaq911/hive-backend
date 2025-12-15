package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.employee.Employee;
import global.ideasoft.hive.hr.domain.employee.Gender;
import global.ideasoft.hive.hr.domain.employee.MaritalStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    Optional<Employee> findByIdentificationNic(String nic);
    Optional<Employee> findByIdentificationPassport(String passport);
    
    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);
    List<Employee> findBySurnameContainingIgnoreCase(String surname);
    
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.surname) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(e.fullName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Employee> searchByName(@Param("searchTerm") String searchTerm, Pageable pageable);
    
    List<Employee> findByNationality(String nationality);
    
    List<Employee> findByGender(Gender gender);
    List<Employee> findByMaritalStatus(MaritalStatus maritalStatus);
    
    List<Employee> findByDateOfBirthBetween(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT e FROM Employee e WHERE " +
           "(:nationalityId IS NULL OR e.nationality = :nationality) AND " +
           "(:gender IS NULL OR e.gender = :gender) AND " +
           "(:maritalStatus IS NULL OR e.maritalStatus = :maritalStatus)")
    Page<Employee> findByCriteria(
            @Param("nationalityId") String nationalityId,
            @Param("gender") Gender gender, 
            @Param("maritalStatus") MaritalStatus maritalStatus,
            Pageable pageable);
    
    boolean existsByIdentificationNic(String nic);
    
    boolean existsByIdentificationPassport(String passport);
} 