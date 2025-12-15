package global.ideasoft.hive.hr.controller;

import global.ideasoft.hive.hr.dto.employment.CreateEmploymentHistoryRequest;
import global.ideasoft.hive.hr.dto.employment.EmploymentHistoryDTO;
import global.ideasoft.hive.hr.service.EmploymentHistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees/{employeeId}/employment-history")
@RequiredArgsConstructor
@Tag(name = "Employment History", description = "API for managing employee employment history")
public class EmploymentHistoryController {
    private final EmploymentHistoryService employmentHistoryService;

    @GetMapping
    @Operation(summary = "Get all employment histories for an employee")
    public ResponseEntity<List<EmploymentHistoryDTO>> getAllEmploymentHistories(
            @Parameter(description = "Employee ID") @PathVariable(name = "employeeId") Long employeeId) {
        return ResponseEntity.ok(employmentHistoryService.findAllEmploymentHistories(employeeId));
    }

    @GetMapping("/paged")
    @Operation(summary = "Get paginated employment histories for an employee")
    public ResponseEntity<Page<EmploymentHistoryDTO>> getAllEmploymentHistoriesPaged(
            @Parameter(description = "Employee ID") @PathVariable(name = "employeeId") Long employeeId,
            Pageable pageable) {
        return ResponseEntity.ok(employmentHistoryService.findAllEmploymentHistoriesPaged(employeeId, pageable));
    }

    @GetMapping("/{employmentHistoryId}")
    @Operation(summary = "Get a specific employment history")
    public ResponseEntity<EmploymentHistoryDTO> getEmploymentHistory(
            @Parameter(description = "Employee ID") @PathVariable(name = "employeeId") Long employeeId,
            @Parameter(description = "Employment History ID") @PathVariable(name = "employmentHistoryId") Long employmentHistoryId) {
        return ResponseEntity.ok(employmentHistoryService.findEmploymentHistoryById(employeeId, employmentHistoryId));
    }

    @PostMapping
    @Operation(summary = "Create a new employment history")
    public ResponseEntity<EmploymentHistoryDTO> createEmploymentHistory(
            @Parameter(description = "Employee ID") @PathVariable(name = "employeeId") Long employeeId,
            @Valid @RequestBody CreateEmploymentHistoryRequest request) {
        return new ResponseEntity<>(
                employmentHistoryService.createEmploymentHistory(employeeId, request),
                HttpStatus.CREATED);
    }

    @PutMapping("/{employmentHistoryId}")
    @Operation(summary = "Update an existing employment history")
    public ResponseEntity<EmploymentHistoryDTO> updateEmploymentHistory(
            @Parameter(description = "Employee ID") @PathVariable(name = "employeeId") Long employeeId,
            @Parameter(description = "Employment History ID") @PathVariable(name = "employmentHistoryId") Long employmentHistoryId,
            @Valid @RequestBody CreateEmploymentHistoryRequest request) {
        return ResponseEntity.ok(employmentHistoryService.updateEmploymentHistory(employeeId, employmentHistoryId, request));
    }

    @DeleteMapping("/{employmentHistoryId}")
    @Operation(summary = "Delete an employment history")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmploymentHistory(
            @Parameter(description = "Employee ID") @PathVariable(name = "employeeId") Long employeeId,
            @Parameter(description = "Employment History ID") @PathVariable(name = "employmentHistoryId") Long employmentHistoryId) {
        employmentHistoryService.deleteEmploymentHistory(employeeId, employmentHistoryId);
    }
} 