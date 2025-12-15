package global.ideasoft.hive.hr.service;

import global.ideasoft.hive.hr.dto.employment.CreateEmploymentHistoryRequest;
import global.ideasoft.hive.hr.dto.employment.EmploymentHistoryDTO;
import global.ideasoft.hive.hr.mapper.EmploymentHistoryMapper;
import global.ideasoft.hive.hr.repository.EmployeeRepository;
import global.ideasoft.hive.hr.repository.EmploymentHistoryRepository;
import global.ideasoft.hive.hr.repository.IndustryRepository;
import global.ideasoft.hive.hr.repository.IndustrySpecializationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmploymentHistoryService {
    private final EmploymentHistoryRepository employmentHistoryRepository;
    private final IndustryRepository industryRepository;
    private final IndustrySpecializationRepository specializationRepository;
    private final EmployeeRepository employeeRepository;
    private final EmploymentHistoryMapper employmentHistoryMapper;

    public List<EmploymentHistoryDTO> findAllEmploymentHistories(Long employeeId) {
        return employmentHistoryRepository.findByEmployeeId(employeeId)
                .stream()
                .map(employmentHistoryMapper::toDTO)
                .toList();
    }

    public Page<EmploymentHistoryDTO> findAllEmploymentHistoriesPaged(Long employeeId, Pageable pageable) {
        return employmentHistoryRepository.findByEmployeeId(employeeId, pageable)
                .map(employmentHistoryMapper::toDTO);
    }

    public EmploymentHistoryDTO findEmploymentHistoryById(Long employeeId, Long id) {
        return employmentHistoryRepository.findById(id)
                .filter(eh -> eh.getEmployee().getId().equals(employeeId))
                .map(employmentHistoryMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Employment history not found"));
    }

    @Transactional
    public EmploymentHistoryDTO createEmploymentHistory(Long employeeId, CreateEmploymentHistoryRequest request) {
        var employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));

        var employmentHistory = employmentHistoryMapper.toEntity(request);
        employmentHistory.setEmployee(employee);

        if (request.getIndustryId() != null) {
            var industry = industryRepository.findById(request.getIndustryId())
                    .orElseThrow(() -> new EntityNotFoundException("Industry not found"));
            employmentHistory.setIndustry(industry);
        }

        if (request.getSpecializationId() != null) {
            var specialization = specializationRepository.findById(request.getSpecializationId())
                    .orElseThrow(() -> new EntityNotFoundException("Specialization not found"));
            employmentHistory.setSpecialization(specialization);
        }


        return employmentHistoryMapper.toDTO(employmentHistoryRepository.save(employmentHistory));
    }

    @Transactional
    public EmploymentHistoryDTO updateEmploymentHistory(Long employeeId, Long id, CreateEmploymentHistoryRequest request) {
        var employmentHistory = employmentHistoryRepository.findById(id)
                .filter(eh -> eh.getEmployee().getId().equals(employeeId))
                .orElseThrow(() -> new EntityNotFoundException("Employment history not found"));

        employmentHistoryMapper.updateEntityFromRequest(request, employmentHistory);

        if (request.getIndustryId() != null) {
            var industry = industryRepository.findById(request.getIndustryId())
                    .orElseThrow(() -> new EntityNotFoundException("Industry not found"));
            employmentHistory.setIndustry(industry);
        }

        if (request.getSpecializationId() != null) {
            var specialization = specializationRepository.findById(request.getSpecializationId())
                    .orElseThrow(() -> new EntityNotFoundException("Specialization not found"));
            employmentHistory.setSpecialization(specialization);
        }

        return employmentHistoryMapper.toDTO(employmentHistoryRepository.save(employmentHistory));
    }

    @Transactional
    public void deleteEmploymentHistory(Long employeeId, Long id) {
        var employmentHistory = employmentHistoryRepository.findById(id)
                .filter(eh -> eh.getEmployee().getId().equals(employeeId))
                .orElseThrow(() -> new EntityNotFoundException("Employment history not found"));
        employmentHistoryRepository.delete(employmentHistory);
    }
} 