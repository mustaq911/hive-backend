package global.ideasoft.hive.hr.controller;

import global.ideasoft.hive.hr.dto.education.CreateProgramRequest;
import global.ideasoft.hive.hr.dto.education.CreateSpecializationRequest;
import global.ideasoft.hive.hr.dto.education.ProgramDTO;
import global.ideasoft.hive.hr.dto.education.SpecializationDTO;
import global.ideasoft.hive.hr.service.EducationManagementService;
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
@RequestMapping("/api/v1/education")
@RequiredArgsConstructor
@Tag(name = "Education Management", description = "API for managing education programs and specializations")
public class EducationManagementController {
    private final EducationManagementService educationManagementService;

    // Program Management Endpoints
    @GetMapping("/programs")
    @Operation(summary = "Get all education programs")
    public ResponseEntity<List<ProgramDTO>> getAllPrograms() {
        return ResponseEntity.ok(educationManagementService.findAllPrograms());
    }

    @GetMapping("/programs/paged")
    @Operation(summary = "Get paginated education programs")
    public ResponseEntity<Page<ProgramDTO>> getAllProgramsPaged(Pageable pageable) {
        return ResponseEntity.ok(educationManagementService.findAllProgramsPaged(pageable));
    }

    @GetMapping("/programs/{id}")
    @Operation(summary = "Get a specific education program")
    public ResponseEntity<ProgramDTO> getProgram(
            @Parameter(description = "Program ID") @PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(educationManagementService.findProgramById(id));
    }

    @PostMapping("/programs")
    @Operation(summary = "Create a new education program")
    public ResponseEntity<ProgramDTO> createProgram(@Valid @RequestBody CreateProgramRequest request) {
        return new ResponseEntity<>(
                educationManagementService.createProgram(request),
                HttpStatus.CREATED);
    }

    @PutMapping("/programs/{id}")
    @Operation(summary = "Update an existing education program")
    public ResponseEntity<ProgramDTO> updateProgram(
            @Parameter(description = "Program ID") @PathVariable(name = "id") Long id,
            @Valid @RequestBody CreateProgramRequest request) {
        return ResponseEntity.ok(educationManagementService.updateProgram(id, request));
    }

    @DeleteMapping("/programs/{id}")
    @Operation(summary = "Delete an education program")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProgram(
            @Parameter(description = "Program ID") @PathVariable(name = "id") Long id) {
        educationManagementService.deleteProgram(id);
    }

    // Specialization Management Endpoints
    @GetMapping("/programs/{programId}/specializations")
    @Operation(summary = "Get all specializations for a program")
    public ResponseEntity<List<SpecializationDTO>> getAllSpecializations(
            @Parameter(description = "Program ID") @PathVariable(name = "programId") Long programId) {
        return ResponseEntity.ok(educationManagementService.findAllSpecializations(programId));
    }

    @GetMapping("/programs/{programId}/specializations/paged")
    @Operation(summary = "Get paginated specializations for a program")
    public ResponseEntity<Page<SpecializationDTO>> getAllSpecializationsPaged(
            @Parameter(description = "Program ID") @PathVariable(name = "programId") Long programId,
            Pageable pageable) {
        return ResponseEntity.ok(educationManagementService.findAllSpecializationsPaged(programId, pageable));
    }

    @GetMapping("/programs/{programId}/specializations/{specializationId}")
    @Operation(summary = "Get a specific specialization")
    public ResponseEntity<SpecializationDTO> getSpecialization(
            @Parameter(description = "Program ID") @PathVariable(name = "programId") Long programId,
            @Parameter(description = "Specialization ID") @PathVariable(name = "specializationId") Long specializationId) {
        return ResponseEntity.ok(educationManagementService.findSpecializationById(programId, specializationId));
    }

    @PostMapping("/programs/{programId}/specializations")
    @Operation(summary = "Create a new specialization")
    public ResponseEntity<SpecializationDTO> createSpecialization(
            @Parameter(description = "Program ID") @PathVariable(name = "programId") Long programId,
            @Valid @RequestBody CreateSpecializationRequest request) {
        return new ResponseEntity<>(
                educationManagementService.createSpecialization(programId, request),
                HttpStatus.CREATED);
    }

    @PutMapping("/programs/{programId}/specializations/{specializationId}")
    @Operation(summary = "Update an existing specialization")
    public ResponseEntity<SpecializationDTO> updateSpecialization(
            @Parameter(description = "Program ID") @PathVariable(name = "programId") Long programId,
            @Parameter(description = "Specialization ID") @PathVariable(name = "specializationId") Long specializationId,
            @Valid @RequestBody CreateSpecializationRequest request) {
        return ResponseEntity.ok(educationManagementService.updateSpecialization(programId, specializationId, request));
    }

    @DeleteMapping("/programs/{programId}/specializations/{specializationId}")
    @Operation(summary = "Delete a specialization")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSpecialization(
            @Parameter(description = "Program ID") @PathVariable(name = "programId") Long programId,
            @Parameter(description = "Specialization ID") @PathVariable(name = "specializationId") Long specializationId) {
        educationManagementService.deleteSpecialization(programId, specializationId);
    }
} 