package global.ideasoft.hive.hr.service;

import global.ideasoft.hive.hr.domain.employee.Employee;
import global.ideasoft.hive.hr.dto.employee.CreateEmployeeRequest;
import global.ideasoft.hive.hr.dto.employee.EmployeeDTO;
import global.ideasoft.hive.hr.exception.ResourceNotFoundException;
import global.ideasoft.hive.hr.mapper.EmployeeMapper;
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
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Transactional(readOnly = true)
    public List<EmployeeDTO> findAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<EmployeeDTO> findAllEmployeesPaged(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(employeeMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public EmployeeDTO findEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return employeeMapper.toDTO(employee);
    }

    @Transactional(readOnly = true)
    public EmployeeDTO findEmployeeByNic(String nic) {
        Employee employee = employeeRepository.findByIdentificationNic(nic)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with NIC: " + nic));
        return employeeMapper.toDTO(employee);
    }

    @Transactional(readOnly = true)
    public EmployeeDTO findEmployeeByPassport(String passport) {
        Employee employee = employeeRepository.findByIdentificationPassport(passport)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with passport: " + passport));
        return employeeMapper.toDTO(employee);
    }

    @Transactional(readOnly = true)
    public Page<EmployeeDTO> searchEmployeesByName(String searchTerm, Pageable pageable) {
        return employeeRepository.searchByName(searchTerm, pageable)
                .map(employeeMapper::toDTO);
    }

    @Transactional
    public EmployeeDTO createEmployee(CreateEmployeeRequest request) {
        Employee employee = employeeMapper.toEntity(request);
        Employee savedEmployee = employeeRepository.save(employee);
        log.info("Created employee with ID: {}", savedEmployee.getId());
        return employeeMapper.toDTO(savedEmployee);
    }

    @Transactional
    public EmployeeDTO updateEmployee(Long id, CreateEmployeeRequest request) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        employeeMapper.updateEntityFromRequest(request, existingEmployee);
        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        log.info("Updated employee with ID: {}", updatedEmployee.getId());
        return employeeMapper.toDTO(updatedEmployee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
        log.info("Deleted employee with ID: {}", id);
    }
}
