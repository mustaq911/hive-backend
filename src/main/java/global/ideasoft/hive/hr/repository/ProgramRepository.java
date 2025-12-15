package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.education.Program;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {
    Optional<Program> findByCode(String code);
    Page<Program> findAllByActiveTrue(Pageable pageable);
} 