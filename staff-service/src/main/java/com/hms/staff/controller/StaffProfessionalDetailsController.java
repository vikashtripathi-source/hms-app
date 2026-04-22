package com.hms.staff.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.staff.dto.StaffProfessionalDetailsDto;
import com.hms.staff.service.StaffProfessionalDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/staff/professional-details")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Staff Professional Details", description = "APIs for managing staff professional details")
public class StaffProfessionalDetailsController {

    private final StaffProfessionalDetailsService professionalDetailsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create staff professional details", description = "Creates professional details for a staff member")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Professional details created successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Staff member not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Professional details already exist")
    })
    public ResponseEntity<ApiResponse<StaffProfessionalDetailsDto>> createProfessionalDetails(
            @Valid @RequestBody StaffProfessionalDetailsDto professionalDetailsDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Creating professional details for staff ID: {} by user: {}", professionalDetailsDto.getStaffId(), userId);
        StaffProfessionalDetailsDto createdDetails = professionalDetailsService.createProfessionalDetails(professionalDetailsDto, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(createdDetails, "Professional details created successfully", "/api/staff/professional-details"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get professional details by ID", description = "Retrieves professional details by their ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Professional details not found")
    })
    public ResponseEntity<ApiResponse<StaffProfessionalDetailsDto>> getProfessionalDetailsById(
            @Parameter(description = "Professional details ID", required = true)
            @PathVariable Long id) {
        
        log.info("Fetching professional details with ID: {}", id);
        StaffProfessionalDetailsDto professionalDetails = professionalDetailsService.getProfessionalDetailsById(id);
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Professional details retrieved successfully", "/api/staff/professional-details/" + id));
    }

    @GetMapping("/staff/{staffId}")
    @Operation(summary = "Get professional details by staff ID", description = "Retrieves professional details by staff member ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Professional details not found")
    })
    public ResponseEntity<ApiResponse<StaffProfessionalDetailsDto>> getProfessionalDetailsByStaffId(
            @Parameter(description = "Staff ID", required = true)
            @PathVariable Integer staffId) {
        
        log.info("Fetching professional details for staff ID: {}", staffId);
        StaffProfessionalDetailsDto professionalDetails = professionalDetailsService.getProfessionalDetailsByStaffId(staffId);
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Professional details retrieved successfully", "/api/staff/professional-details/staff/" + staffId));
    }

    @GetMapping("/specialisation/{specialisation}")
    @Operation(summary = "Get professional details by specialisation", description = "Retrieves professional details by specialisation")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffProfessionalDetailsDto>>> getProfessionalDetailsBySpecialisation(
            @Parameter(description = "Specialisation", required = true)
            @PathVariable String specialisation) {
        
        log.info("Fetching professional details by specialisation: {}", specialisation);
        List<StaffProfessionalDetailsDto> professionalDetails = professionalDetailsService.getProfessionalDetailsBySpecialisation(specialisation);
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Professional details retrieved successfully", "/api/staff/professional-details/specialisation/" + specialisation));
    }

    @GetMapping("/medical-council/{councilName}")
    @Operation(summary = "Get professional details by medical council", description = "Retrieves professional details by medical council name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffProfessionalDetailsDto>>> getProfessionalDetailsByMedicalCouncil(
            @Parameter(description = "Medical council name", required = true)
            @PathVariable String councilName) {
        
        log.info("Fetching professional details by medical council: {}", councilName);
        List<StaffProfessionalDetailsDto> professionalDetails = professionalDetailsService.getProfessionalDetailsByMedicalCouncil(councilName);
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Professional details retrieved successfully", "/api/staff/professional-details/medical-council/" + councilName));
    }

    @GetMapping("/qualification/{qualification}")
    @Operation(summary = "Get professional details by qualification", description = "Retrieves professional details by primary qualification")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffProfessionalDetailsDto>>> getProfessionalDetailsByQualification(
            @Parameter(description = "Primary qualification", required = true)
            @PathVariable String qualification) {
        
        log.info("Fetching professional details by qualification: {}", qualification);
        List<StaffProfessionalDetailsDto> professionalDetails = professionalDetailsService.getProfessionalDetailsByQualification(qualification);
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Professional details retrieved successfully", "/api/staff/professional-details/qualification/" + qualification));
    }

    @GetMapping("/experience")
    @Operation(summary = "Get professional details by minimum experience", description = "Retrieves professional details with minimum experience")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffProfessionalDetailsDto>>> getProfessionalDetailsByExperience(
            @Parameter(description = "Minimum experience in years", required = true)
            @RequestParam BigDecimal minExperience) {
        
        log.info("Fetching professional details with minimum experience: {}", minExperience);
        List<StaffProfessionalDetailsDto> professionalDetails = professionalDetailsService.getProfessionalDetailsByExperience(minExperience);
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Professional details retrieved successfully", "/api/staff/professional-details/experience"));
    }

    @GetMapping("/expired-registrations")
    @Operation(summary = "Get expired registrations", description = "Retrieves professional details with expired registrations")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffProfessionalDetailsDto>>> getExpiredRegistrations() {
        log.info("Fetching professional details with expired registrations");
        List<StaffProfessionalDetailsDto> professionalDetails = professionalDetailsService.getExpiredRegistrations();
        
        return ResponseEntity.ok(ApiResponse.success(professionalDetails, "Expired registrations retrieved successfully", "/api/staff/professional-details/expired-registrations"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update professional details", description = "Updates professional details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details updated successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Professional details not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Professional details data conflict")
    })
    public ResponseEntity<ApiResponse<StaffProfessionalDetailsDto>> updateProfessionalDetails(
            @Parameter(description = "Professional details ID", required = true)
            @PathVariable Long id,
            
            @Valid @RequestBody StaffProfessionalDetailsDto professionalDetailsDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Updating professional details with ID: {} by user: {}", id, userId);
        StaffProfessionalDetailsDto updatedDetails = professionalDetailsService.updateProfessionalDetails(id, professionalDetailsDto, userId);
        
        return ResponseEntity.ok(ApiResponse.success(updatedDetails, "Professional details updated successfully", "/api/staff/professional-details/" + id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete professional details", description = "Deletes professional details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Professional details deleted successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Professional details not found")
    })
    public ResponseEntity<ApiResponse<Void>> deleteProfessionalDetails(
            @Parameter(description = "Professional details ID", required = true)
            @PathVariable Long id) {
        
        log.info("Deleting professional details with ID: {}", id);
        professionalDetailsService.deleteProfessionalDetails(id);
        
        return ResponseEntity.ok(ApiResponse.success(null, "Professional details deleted successfully", "/api/staff/professional-details/" + id));
    }
}
