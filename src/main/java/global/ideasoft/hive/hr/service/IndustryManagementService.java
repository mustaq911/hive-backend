package global.ideasoft.hive.hr.service;

import global.ideasoft.hive.hr.domain.industry.Industry;
import global.ideasoft.hive.hr.domain.industry.IndustrySpecialization;
import global.ideasoft.hive.hr.dto.industry.CreateIndustryRequest;
import global.ideasoft.hive.hr.dto.industry.CreateIndustrySpecializationRequest;
import global.ideasoft.hive.hr.dto.industry.IndustryDTO;
import global.ideasoft.hive.hr.dto.industry.IndustrySpecializationDTO;
import global.ideasoft.hive.hr.exception.ResourceNotFoundException;
import global.ideasoft.hive.hr.mapper.IndustryMapper;
import global.ideasoft.hive.hr.mapper.IndustrySpecializationMapper;
import global.ideasoft.hive.hr.repository.IndustryRepository;
import global.ideasoft.hive.hr.repository.IndustrySpecializationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class IndustryManagementService {
    private final IndustryRepository industryRepository;
    private final IndustrySpecializationRepository specializationRepository;
    private final IndustryMapper industryMapper;
    private final IndustrySpecializationMapper specializationMapper;

    // Industry Management Methods
    @Transactional(readOnly = true)
    public List<IndustryDTO> findAllIndustries() {
        return industryRepository.findAll().stream()
                .filter(Industry::isActive)
                .map(industryMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<IndustryDTO> findAllIndustriesPaged(Pageable pageable) {
        return industryRepository.findAllByActiveTrue(pageable)
                .map(industryMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public IndustryDTO findIndustryById(Long id) {
        return industryRepository.findById(id)
                .map(industryMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Industry not found with id: " + id));
    }

    @Transactional
    public IndustryDTO createIndustry(CreateIndustryRequest request) {
        if (industryRepository.findByCode(request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Industry with code " + request.getCode() + " already exists");
        }

        Industry industry = industryMapper.toEntity(request);
        industry.setActive(true);
        Industry savedIndustry = industryRepository.save(industry);
        log.info("Created industry with ID: {}", savedIndustry.getId());
        return industryMapper.toDTO(savedIndustry);
    }

    @Transactional
    public IndustryDTO updateIndustry(Long id, CreateIndustryRequest request) {
        Industry industry = industryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Industry not found with id: " + id));

        if (!industry.getCode().equals(request.getCode()) &&
                industryRepository.findByCode(request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Industry with code " + request.getCode() + " already exists");
        }

        industryMapper.updateEntityFromRequest(request, industry);
        Industry updatedIndustry = industryRepository.save(industry);
        log.info("Updated industry with ID: {}", updatedIndustry.getId());
        return industryMapper.toDTO(updatedIndustry);
    }

    @Transactional
    public void deleteIndustry(Long id) {
        Industry industry = industryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Industry not found with id: " + id));

        industry.setActive(false);
        industryRepository.save(industry);
        log.info("Soft deleted industry with ID: {}", id);
    }

    // Industry Specialization Management Methods
    @Transactional(readOnly = true)
    public List<IndustrySpecializationDTO> findAllSpecializations(Long industryId) {
        Industry industry = getIndustry(industryId);
        return specializationRepository.findByIndustry(industry).stream()
                .filter(IndustrySpecialization::isActive)
                .map(specializationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<IndustrySpecializationDTO> findAllSpecializationsPaged(Long industryId, Pageable pageable) {
        Industry industry = getIndustry(industryId);
        return specializationRepository.findByIndustryAndActiveTrue(industry, pageable)
                .map(specializationMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public IndustrySpecializationDTO findSpecializationById(Long industryId, Long specializationId) {
        Industry industry = getIndustry(industryId);
        return specializationRepository.findById(specializationId)
                .filter(specialization -> specialization.getIndustry().equals(industry))
                .map(specializationMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specialization not found with id: " + specializationId + " for industry: " + industryId));
    }

    @Transactional
    public IndustrySpecializationDTO createSpecialization(Long industryId, CreateIndustrySpecializationRequest request) {
        Industry industry = getIndustry(industryId);

        if (specializationRepository.findByIndustryAndCode(industry, request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Specialization with code " + request.getCode() + 
                    " already exists for industry: " + industryId);
        }

        IndustrySpecialization specialization = specializationMapper.toEntity(request);
        specialization.setIndustry(industry);
        specialization.setActive(true);

        IndustrySpecialization savedSpecialization = specializationRepository.save(specialization);
        log.info("Created specialization with ID: {} for industry: {}", 
                savedSpecialization.getId(), industryId);
        return specializationMapper.toDTO(savedSpecialization);
    }

    @Transactional
    public IndustrySpecializationDTO updateSpecialization(Long industryId, Long specializationId, 
            CreateIndustrySpecializationRequest request) {
        Industry industry = getIndustry(industryId);
        IndustrySpecialization specialization = specializationRepository.findById(specializationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specialization not found with id: " + specializationId));

        if (!specialization.getIndustry().equals(industry)) {
            throw new ResourceNotFoundException("Specialization not found for industry: " + industryId);
        }

        if (!specialization.getCode().equals(request.getCode()) &&
                specializationRepository.findByIndustryAndCode(industry, request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Specialization with code " + request.getCode() + 
                    " already exists for industry: " + industryId);
        }

        specializationMapper.updateEntityFromRequest(request, specialization);
        IndustrySpecialization updatedSpecialization = specializationRepository.save(specialization);
        log.info("Updated specialization with ID: {} for industry: {}", 
                updatedSpecialization.getId(), industryId);
        return specializationMapper.toDTO(updatedSpecialization);
    }

    @Transactional
    public void deleteSpecialization(Long industryId, Long specializationId) {
        Industry industry = getIndustry(industryId);
        IndustrySpecialization specialization = specializationRepository.findById(specializationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specialization not found with id: " + specializationId));

        if (!specialization.getIndustry().equals(industry)) {
            throw new ResourceNotFoundException("Specialization not found for industry: " + industryId);
        }

        specialization.setActive(false);
        specializationRepository.save(specialization);
        log.info("Soft deleted specialization with ID: {} for industry: {}", specializationId, industryId);
    }

    private Industry getIndustry(Long industryId) {
        return industryRepository.findById(industryId)
                .orElseThrow(() -> new ResourceNotFoundException("Industry not found with id: " + industryId));
    }
} 