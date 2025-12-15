package global.ideasoft.hive.hr.controller;

import global.ideasoft.hive.hr.dto.employee.document.CreateEmployeeDocumentRequest;
import global.ideasoft.hive.hr.dto.employee.document.EmployeeDocumentDTO;
import global.ideasoft.hive.hr.service.EmployeeDocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees/{id}/documents")
@RequiredArgsConstructor
public class EmployeeDocumentController {

    private final EmployeeDocumentService documentService;

    @GetMapping
    public ResponseEntity<List<EmployeeDocumentDTO>> getEmployeeDocuments(
            @PathVariable(name = "id") Long employeeId) {
        return ResponseEntity.ok(documentService.getEmployeeDocuments(employeeId));
    }

    @GetMapping("/{documentId}")
    public ResponseEntity<EmployeeDocumentDTO> getEmployeeDocument(
            @PathVariable(name = "id") Long employeeId,
            @PathVariable Long documentId) {
        return ResponseEntity.ok(documentService.getEmployeeDocument(employeeId, documentId));
    }

    @PostMapping
    public ResponseEntity<EmployeeDocumentDTO> createEmployeeDocument(
            @PathVariable(name = "id") Long employeeId,
            @Valid @RequestBody CreateEmployeeDocumentRequest request) {
        EmployeeDocumentDTO createdDocument = documentService.createEmployeeDocument(employeeId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDocument);
    }

    @PutMapping("/{documentId}")
    public ResponseEntity<EmployeeDocumentDTO> updateEmployeeDocument(
            @PathVariable(name = "id") Long employeeId,
            @PathVariable Long documentId,
            @Valid @RequestBody CreateEmployeeDocumentRequest request) {
        return ResponseEntity.ok(documentService.updateEmployeeDocument(employeeId, documentId, request));
    }

    @DeleteMapping("/{documentId}")
    public ResponseEntity<Void> deleteEmployeeDocument(
            @PathVariable(name = "id") Long employeeId,
            @PathVariable Long documentId) {
        documentService.deleteEmployeeDocument(employeeId, documentId);
        return ResponseEntity.noContent().build();
    }
} 