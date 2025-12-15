package global.ideasoft.hive.hr.controller;

import global.ideasoft.hive.hr.dto.industry.CreateIndustryRequest;
import global.ideasoft.hive.hr.dto.industry.CreateIndustrySpecializationRequest;
import global.ideasoft.hive.hr.dto.industry.IndustryDTO;
import global.ideasoft.hive.hr.dto.industry.IndustrySpecializationDTO;
import global.ideasoft.hive.hr.service.IndustryManagementService;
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
@RequestMapping("/api/v1/industries")
@RequiredArgsConstructor
@Tag(name = "Industry Management", description = "API for managing industries and their specializations")
public class IndustryManagementController {
    private final IndustryManagementService industryManagementService;

    // Industry Management Endpoints
    @GetMapping
    @Operation(summary = "Get all industries")
    public ResponseEntity<List<IndustryDTO>> getAllIndustries() {
        return ResponseEntity.ok(industryManagementService.findAllIndustries());
    }

    @GetMapping("/paged")
    @Operation(summary = "Get paginated industries")
    public ResponseEntity<Page<IndustryDTO>> getAllIndustriesPaged(Pageable pageable) {
        return ResponseEntity.ok(industryManagementService.findAllIndustriesPaged(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a specific industry")
    public ResponseEntity<IndustryDTO> getIndustry(
            @Parameter(description = "Industry ID") @PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(industryManagementService.findIndustryById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new industry")
    public ResponseEntity<IndustryDTO> createIndustry(@Valid @RequestBody CreateIndustryRequest request) {
        return new ResponseEntity<>(
                industryManagementService.createIndustry(request),
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing industry")
    public ResponseEntity<IndustryDTO> updateIndustry(
            @Parameter(description = "Industry ID") @PathVariable(name = "id") Long id,
            @Valid @RequestBody CreateIndustryRequest request) {
        return ResponseEntity.ok(industryManagementService.updateIndustry(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an industry")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIndustry(
            @Parameter(description = "Industry ID") @PathVariable(name = "id") Long id) {
        industryManagementService.deleteIndustry(id);
    }

    // Industry Specialization Management Endpoints
    @GetMapping("/{industryId}/specializations")
    @Operation(summary = "Get all specializations for an industry")
    public ResponseEntity<List<IndustrySpecializationDTO>> getAllSpecializations(
            @Parameter(description = "Industry ID") @PathVariable(name = "industryId") Long industryId) {
        return ResponseEntity.ok(industryManagementService.findAllSpecializations(industryId));
    }

    @GetMapping("/{industryId}/specializations/paged")
    @Operation(summary = "Get paginated specializations for an industry")
    public ResponseEntity<Page<IndustrySpecializationDTO>> getAllSpecializationsPaged(
            @Parameter(description = "Industry ID") @PathVariable(name = "industryId") Long industryId,
            Pageable pageable) {
        return ResponseEntity.ok(industryManagementService.findAllSpecializationsPaged(industryId, pageable));
    }

    @GetMapping("/{industryId}/specializations/{specializationId}")
    @Operation(summary = "Get a specific specialization")
    public ResponseEntity<IndustrySpecializationDTO> getSpecialization(
            @Parameter(description = "Industry ID") @PathVariable(name = "industryId") Long industryId,
            @Parameter(description = "Specialization ID") @PathVariable(name = "specializationId") Long specializationId) {
        return ResponseEntity.ok(industryManagementService.findSpecializationById(industryId, specializationId));
    }

    @PostMapping("/{industryId}/specializations")
    @Operation(summary = "Create a new specialization")
    public ResponseEntity<IndustrySpecializationDTO> createSpecialization(
            @Parameter(description = "Industry ID") @PathVariable(name = "industryId") Long industryId,
            @Valid @RequestBody CreateIndustrySpecializationRequest request) {
        return new ResponseEntity<>(
                industryManagementService.createSpecialization(industryId, request),
                HttpStatus.CREATED);
    }

    @PutMapping("/{industryId}/specializations/{specializationId}")
    @Operation(summary = "Update an existing specialization")
    public ResponseEntity<IndustrySpecializationDTO> updateSpecialization(
            @Parameter(description = "Industry ID") @PathVariable(name = "industryId") Long industryId,
            @Parameter(description = "Specialization ID") @PathVariable(name = "specializationId") Long specializationId,
            @Valid @RequestBody CreateIndustrySpecializationRequest request) {
        return ResponseEntity.ok(industryManagementService.updateSpecialization(industryId, specializationId, request));
    }

    @DeleteMapping("/{industryId}/specializations/{specializationId}")
    @Operation(summary = "Delete a specialization")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSpecialization(
            @Parameter(description = "Industry ID") @PathVariable(name = "industryId") Long industryId,
            @Parameter(description = "Specialization ID") @PathVariable(name = "specializationId") Long specializationId) {
        industryManagementService.deleteSpecialization(industryId, specializationId);
    }
} 