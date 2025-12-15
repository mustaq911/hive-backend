package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.industry.Industry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IndustryRepository extends JpaRepository<Industry, Long> {
    Optional<Industry> findByCode(String code);
    Page<Industry> findAllByActiveTrue(Pageable pageable);
} 