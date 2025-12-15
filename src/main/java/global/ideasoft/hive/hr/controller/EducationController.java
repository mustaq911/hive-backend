package global.ideasoft.hive.hr.controller;

import global.ideasoft.hive.hr.dto.education.CreateEducationRequest;
import global.ideasoft.hive.hr.dto.education.EducationDTO;
import global.ideasoft.hive.hr.service.EducationService;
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
@RequestMapping("/api/v1/employees/{employeeId}/education")
@RequiredArgsConstructor
@Tag(name = "Employee Education", description = "API for managing employee education records")
public class EducationController {

    private final EducationService educationService;

    @GetMapping
    @Operation(summary = "Get all education records for an employee")
    public ResponseEntity<List<EducationDTO>> getAllEducations(
            @Parameter(description = "Employee ID") @PathVariable Long employeeId) {
        return ResponseEntity.ok(educationService.findAllEducations(employeeId));
    }

    @GetMapping("/paged")
    @Operation(summary = "Get paginated education records for an employee")
    public ResponseEntity<Page<EducationDTO>> getAllEducationsPaged(
            @Parameter(description = "Employee ID") @PathVariable Long employeeId,
            Pageable pageable) {
        return ResponseEntity.ok(educationService.findAllEducationsPaged(employeeId, pageable));
    }

    @GetMapping("/{educationId}")
    @Operation(summary = "Get a specific education record")
    public ResponseEntity<EducationDTO> getEducation(
            @Parameter(description = "Employee ID") @PathVariable Long employeeId,
            @Parameter(description = "Education record ID") @PathVariable Long educationId) {
        return ResponseEntity.ok(educationService.findEducationById(employeeId, educationId));
    }

    @PostMapping
    @Operation(summary = "Create a new education record")
    public ResponseEntity<EducationDTO> createEducation(
            @Parameter(description = "Employee ID") @PathVariable Long employeeId,
            @Valid @RequestBody CreateEducationRequest request) {
        return new ResponseEntity<>(
                educationService.createEducation(employeeId, request),
                HttpStatus.CREATED);
    }

    @PutMapping("/{educationId}")
    @Operation(summary = "Update an existing education record")
    public ResponseEntity<EducationDTO> updateEducation(
            @Parameter(description = "Employee ID") @PathVariable Long employeeId,
            @Parameter(description = "Education record ID") @PathVariable Long educationId,
            @Valid @RequestBody CreateEducationRequest request) {
        return ResponseEntity.ok(educationService.updateEducation(employeeId, educationId, request));
    }

    @DeleteMapping("/{educationId}")
    @Operation(summary = "Delete an education record")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEducation(
            @Parameter(description = "Employee ID") @PathVariable Long employeeId,
            @Parameter(description = "Education record ID") @PathVariable Long educationId) {
        educationService.deleteEducation(employeeId, educationId);
    }
} 