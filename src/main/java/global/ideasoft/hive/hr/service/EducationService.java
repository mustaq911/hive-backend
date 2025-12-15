package global.ideasoft.hive.hr.service;

import global.ideasoft.hive.hr.domain.education.Education;
import global.ideasoft.hive.hr.domain.employee.Employee;
import global.ideasoft.hive.hr.dto.education.CreateEducationRequest;
import global.ideasoft.hive.hr.dto.education.EducationDTO;
import global.ideasoft.hive.hr.exception.ResourceNotFoundException;
import global.ideasoft.hive.hr.mapper.EducationMapper;
import global.ideasoft.hive.hr.repository.EducationRepository;
import global.ideasoft.hive.hr.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EducationService {

    private final EducationRepository educationRepository;
    private final EmployeeRepository employeeRepository;
    private final EducationMapper educationMapper;

    @Autowired
    public EducationService(EducationRepository educationRepository,
                          EmployeeRepository employeeRepository,
                          EducationMapper educationMapper) {
        this.educationRepository = educationRepository;
        this.employeeRepository = employeeRepository;
        this.educationMapper = educationMapper;
    }

    @Transactional(readOnly = true)
    public List<EducationDTO> findAllEducations(Long employeeId) {
        Employee employee = getEmployee(employeeId);
        return educationRepository.findByEmployee(employee).stream()
                .map(educationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<EducationDTO> findAllEducationsPaged(Long employeeId, Pageable pageable) {
        Employee employee = getEmployee(employeeId);
        return educationRepository.findByEmployee(employee, pageable)
                .map(educationMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public EducationDTO findEducationById(Long employeeId, Long educationId) {
        Employee employee = getEmployee(employeeId);
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new ResourceNotFoundException("Education not found with id: " + educationId));
        
        if (!education.getEmployee().equals(employee)) {
            throw new ResourceNotFoundException("Education not found for employee: " + employeeId);
        }
        
        return educationMapper.toDTO(education);
    }

    @Transactional
    public EducationDTO createEducation(Long employeeId, CreateEducationRequest request) {
        Employee employee = getEmployee(employeeId);
        Education education = educationMapper.toEntity(request);
        education.setEmployee(employee);
        
        Education savedEducation = educationRepository.save(education);
        log.info("Created education with ID: {} for employee: {}", savedEducation.getId(), employeeId);
        return educationMapper.toDTO(savedEducation);
    }

    @Transactional
    public EducationDTO updateEducation(Long employeeId, Long educationId, CreateEducationRequest request) {
        Employee employee = getEmployee(employeeId);
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new ResourceNotFoundException("Education not found with id: " + educationId));
        
        if (!education.getEmployee().equals(employee)) {
            throw new ResourceNotFoundException("Education not found for employee: " + employeeId);
        }
        
        educationMapper.updateEntityFromRequest(request, education);
        Education updatedEducation = educationRepository.save(education);
        log.info("Updated education with ID: {} for employee: {}", updatedEducation.getId(), employeeId);
        return educationMapper.toDTO(updatedEducation);
    }

    @Transactional
    public void deleteEducation(Long employeeId, Long educationId) {
        Employee employee = getEmployee(employeeId);
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new ResourceNotFoundException("Education not found with id: " + educationId));
        
        if (!education.getEmployee().equals(employee)) {
            throw new ResourceNotFoundException("Education not found for employee: " + employeeId);
        }
        
        educationRepository.delete(education);
        log.info("Deleted education with ID: {} for employee: {}", educationId, employeeId);
    }

    private Employee getEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
    }
} 