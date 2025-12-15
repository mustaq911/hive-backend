package global.ideasoft.hive.hr.service;

import global.ideasoft.hive.hr.domain.employee.Employee;
import global.ideasoft.hive.hr.domain.employee.EmployeeDocument;
import global.ideasoft.hive.hr.dto.employee.document.CreateEmployeeDocumentRequest;
import global.ideasoft.hive.hr.dto.employee.document.EmployeeDocumentDTO;
import global.ideasoft.hive.hr.exception.ResourceNotFoundException;
import global.ideasoft.hive.hr.mapper.EmployeeDocumentMapper;
import global.ideasoft.hive.hr.repository.EmployeeDocumentRepository;
import global.ideasoft.hive.hr.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeDocumentService {

    private final EmployeeDocumentRepository documentRepository;
    private final EmployeeRepository employeeRepository;
    private final EmployeeDocumentMapper documentMapper;

    @Transactional(readOnly = true)
    public List<EmployeeDocumentDTO> getEmployeeDocuments(Long employeeId) {
        return documentRepository.findByEmployeeId(employeeId).stream()
                .map(documentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EmployeeDocumentDTO getEmployeeDocument(Long employeeId, Long documentId) {
        EmployeeDocument document = findDocumentByIdAndEmployeeId(documentId, employeeId);
        return documentMapper.toDTO(document);
    }

    @Transactional
    public EmployeeDocumentDTO createEmployeeDocument(Long employeeId, CreateEmployeeDocumentRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));

        if (documentRepository.existsByDocumentRef(request.getDocumentRef())) {
            throw new IllegalArgumentException("Document with reference " + request.getDocumentRef() + " already exists");
        }

        EmployeeDocument document = documentMapper.toEntity(request);
        document.setEmployee(employee);
        EmployeeDocument savedDocument = documentRepository.save(document);
        log.info("Created document with ID: {} for employee ID: {}", savedDocument.getId(), employeeId);
        return documentMapper.toDTO(savedDocument);
    }

    @Transactional
    public EmployeeDocumentDTO updateEmployeeDocument(Long employeeId, Long documentId, CreateEmployeeDocumentRequest request) {
        EmployeeDocument document = findDocumentByIdAndEmployeeId(documentId, employeeId);
        documentMapper.updateEntityFromRequest(request, document);
        EmployeeDocument updatedDocument = documentRepository.save(document);
        log.info("Updated document with ID: {} for employee ID: {}", documentId, employeeId);
        return documentMapper.toDTO(updatedDocument);
    }

    @Transactional
    public void deleteEmployeeDocument(Long employeeId, Long documentId) {
        EmployeeDocument document = findDocumentByIdAndEmployeeId(documentId, employeeId);
        documentRepository.delete(document);
        log.info("Deleted document with ID: {} for employee ID: {}", documentId, employeeId);
    }

    private EmployeeDocument findDocumentByIdAndEmployeeId(Long documentId, Long employeeId) {
        return documentRepository.findById(documentId)
                .filter(doc -> doc.getEmployee().getId().equals(employeeId))
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Document not found with id: " + documentId + " for employee: " + employeeId));
    }
} 