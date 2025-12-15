package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.education.Program;
import global.ideasoft.hive.hr.domain.education.Specialization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpecializationRepository extends JpaRepository<Specialization, Long> {
    Optional<Specialization> findByProgramAndCode(Program program, String code);
    List<Specialization> findByProgram(Program program);
    Page<Specialization> findByProgramAndActiveTrue(Program program, Pageable pageable);
} 