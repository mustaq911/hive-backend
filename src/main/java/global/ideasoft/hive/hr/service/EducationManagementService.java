package global.ideasoft.hive.hr.service;

import global.ideasoft.hive.hr.domain.education.Program;
import global.ideasoft.hive.hr.domain.education.Specialization;
import global.ideasoft.hive.hr.dto.education.CreateProgramRequest;
import global.ideasoft.hive.hr.dto.education.CreateSpecializationRequest;
import global.ideasoft.hive.hr.dto.education.ProgramDTO;
import global.ideasoft.hive.hr.dto.education.SpecializationDTO;
import global.ideasoft.hive.hr.exception.ResourceNotFoundException;
import global.ideasoft.hive.hr.mapper.ProgramMapper;
import global.ideasoft.hive.hr.mapper.SpecializationMapper;
import global.ideasoft.hive.hr.repository.ProgramRepository;
import global.ideasoft.hive.hr.repository.SpecializationRepository;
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
public class EducationManagementService {
    private final ProgramRepository programRepository;
    private final SpecializationRepository specializationRepository;
    private final ProgramMapper programMapper;
    private final SpecializationMapper specializationMapper;

    // Program Management Methods
    @Transactional(readOnly = true)
    public List<ProgramDTO> findAllPrograms() {
        return programRepository.findAll().stream()
                .filter(Program::isActive)
                .map(programMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<ProgramDTO> findAllProgramsPaged(Pageable pageable) {
        return programRepository.findAllByActiveTrue(pageable)
                .map(programMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public ProgramDTO findProgramById(Long id) {
        return programRepository.findById(id)
                .map(programMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));
    }

    @Transactional
    public ProgramDTO createProgram(CreateProgramRequest request) {
        if (programRepository.findByCode(request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Program with code " + request.getCode() + " already exists");
        }

        Program program = programMapper.toEntity(request);
        program.setActive(true);
        Program savedProgram = programRepository.save(program);
        log.info("Created program with ID: {}", savedProgram.getId());
        return programMapper.toDTO(savedProgram);
    }

    @Transactional
    public ProgramDTO updateProgram(Long id, CreateProgramRequest request) {
        Program program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));

        if (!program.getCode().equals(request.getCode()) &&
                programRepository.findByCode(request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Program with code " + request.getCode() + " already exists");
        }

        programMapper.updateEntityFromRequest(request, program);
        Program updatedProgram = programRepository.save(program);
        log.info("Updated program with ID: {}", updatedProgram.getId());
        return programMapper.toDTO(updatedProgram);
    }

    @Transactional
    public void deleteProgram(Long id) {
        Program program = programRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + id));

        program.setActive(false);
        programRepository.save(program);
        log.info("Soft deleted program with ID: {}", id);
    }

    // Specialization Management Methods
    @Transactional(readOnly = true)
    public List<SpecializationDTO> findAllSpecializations(Long programId) {
        Program program = getProgram(programId);
        return specializationRepository.findByProgram(program).stream()
                .filter(Specialization::isActive)
                .map(specializationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<SpecializationDTO> findAllSpecializationsPaged(Long programId, Pageable pageable) {
        Program program = getProgram(programId);
        return specializationRepository.findByProgramAndActiveTrue(program, pageable)
                .map(specializationMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public SpecializationDTO findSpecializationById(Long programId, Long specializationId) {
        Program program = getProgram(programId);
        return specializationRepository.findById(specializationId)
                .filter(specialization -> specialization.getProgram().equals(program))
                .map(specializationMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specialization not found with id: " + specializationId + " for program: " + programId));
    }

    @Transactional
    public SpecializationDTO createSpecialization(Long programId, CreateSpecializationRequest request) {
        Program program = getProgram(programId);

        if (specializationRepository.findByProgramAndCode(program, request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Specialization with code " + request.getCode() + 
                    " already exists for program: " + programId);
        }

        Specialization specialization = specializationMapper.toEntity(request);
        specialization.setProgram(program);
        specialization.setActive(true);

        Specialization savedSpecialization = specializationRepository.save(specialization);
        log.info("Created specialization with ID: {} for program: {}", 
                savedSpecialization.getId(), programId);
        return specializationMapper.toDTO(savedSpecialization);
    }

    @Transactional
    public SpecializationDTO updateSpecialization(Long programId, Long specializationId, 
            CreateSpecializationRequest request) {
        Program program = getProgram(programId);
        Specialization specialization = specializationRepository.findById(specializationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specialization not found with id: " + specializationId));

        if (!specialization.getProgram().equals(program)) {
            throw new ResourceNotFoundException("Specialization not found for program: " + programId);
        }

        if (!specialization.getCode().equals(request.getCode()) &&
                specializationRepository.findByProgramAndCode(program, request.getCode()).isPresent()) {
            throw new IllegalArgumentException("Specialization with code " + request.getCode() + 
                    " already exists for program: " + programId);
        }

        specializationMapper.updateEntityFromRequest(request, specialization);
        Specialization updatedSpecialization = specializationRepository.save(specialization);
        log.info("Updated specialization with ID: {} for program: {}", 
                updatedSpecialization.getId(), programId);
        return specializationMapper.toDTO(updatedSpecialization);
    }

    @Transactional
    public void deleteSpecialization(Long programId, Long specializationId) {
        Program program = getProgram(programId);
        Specialization specialization = specializationRepository.findById(specializationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Specialization not found with id: " + specializationId));

        if (!specialization.getProgram().equals(program)) {
            throw new ResourceNotFoundException("Specialization not found for program: " + programId);
        }

        specialization.setActive(false);
        specializationRepository.save(specialization);
        log.info("Soft deleted specialization with ID: {} for program: {}", specializationId, programId);
    }

    private Program getProgram(Long programId) {
        return programRepository.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with id: " + programId));
    }
} 