package global.ideasoft.hive.hr.repository;

import global.ideasoft.hive.hr.domain.industry.Industry;
import global.ideasoft.hive.hr.domain.industry.IndustrySpecialization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IndustrySpecializationRepository extends JpaRepository<IndustrySpecialization, Long> {
    Optional<IndustrySpecialization> findByIndustryAndCode(Industry industry, String code);
    List<IndustrySpecialization> findByIndustry(Industry industry);
    Page<IndustrySpecialization> findByIndustryAndActiveTrue(Industry industry, Pageable pageable);
} 