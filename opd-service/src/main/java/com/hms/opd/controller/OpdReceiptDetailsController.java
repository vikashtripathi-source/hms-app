package com.hms.opd.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.opd.dto.OpdReceiptDetailsDto;
import com.hms.opd.service.OpdReceiptDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/opd/receipts")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "OPD Receipt Management", description = "APIs for managing OPD receipts")
public class OpdReceiptDetailsController {

    private final OpdReceiptDetailsService receiptDetailsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new OPD receipt", description = "Creates a new OPD receipt in the system")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "OPD receipt created successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "OPD receipt already exists")
    })
    public ResponseEntity<ApiResponse<OpdReceiptDetailsDto>> createReceipt(
            @Valid @RequestBody OpdReceiptDetailsDto receiptDetailsDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Creating new OPD receipt by user: {}", userId);
        OpdReceiptDetailsDto createdReceipt = receiptDetailsService.createReceipt(receiptDetailsDto, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(createdReceipt, "OPD receipt created successfully", "/api/opd/receipts"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get OPD receipt by ID", description = "Retrieves OPD receipt details by their ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipt found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "OPD receipt not found")
    })
    public ResponseEntity<ApiResponse<OpdReceiptDetailsDto>> getReceiptById(
            @Parameter(description = "OPD receipt ID", required = true)
            @PathVariable Long id) {
        
        log.info("Fetching OPD receipt with ID: {}", id);
        OpdReceiptDetailsDto receipt = receiptDetailsService.getReceiptById(id);
        
        return ResponseEntity.ok(ApiResponse.success(receipt, "OPD receipt retrieved successfully", "/api/opd/receipts/" + id));
    }

    @GetMapping("/receipt-no/{receiptNo}")
    @Operation(summary = "Get OPD receipt by receipt number", description = "Retrieves OPD receipt details by receipt number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipt found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "OPD receipt not found")
    })
    public ResponseEntity<ApiResponse<OpdReceiptDetailsDto>> getReceiptByReceiptNo(
            @Parameter(description = "Receipt number", required = true)
            @PathVariable String receiptNo) {
        
        log.info("Fetching OPD receipt with receipt number: {}", receiptNo);
        OpdReceiptDetailsDto receipt = receiptDetailsService.getReceiptByReceiptNo(receiptNo);
        
        return ResponseEntity.ok(ApiResponse.success(receipt, "OPD receipt retrieved successfully", "/api/opd/receipts/receipt-no/" + receiptNo));
    }

    @GetMapping("/search")
    @Operation(summary = "Search OPD receipts", description = "Search OPD receipts by various criteria with pagination")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Page<OpdReceiptDetailsDto>>> searchReceipts(
            @Parameter(description = "Receipt number to search")
            @RequestParam(required = false) String receiptNo,
            
            @Parameter(description = "Patient ID filter")
            @RequestParam(required = false) Integer patientId,
            
            @Parameter(description = "Doctor ID filter")
            @RequestParam(required = false) Integer doctorId,
            
            @Parameter(description = "Department ID filter")
            @RequestParam(required = false) Integer departmentId,
            
            @Parameter(description = "Visit date from filter")
            @RequestParam(required = false) LocalDate visitDateFrom,
            
            @Parameter(description = "Visit date to filter")
            @RequestParam(required = false) LocalDate visitDateTo,
            
            @Parameter(description = "Payment status filter")
            @RequestParam(required = false) com.hms.common.enums.PaymentStatusEnum paymentStatus,
            
            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size,
            
            @Parameter(description = "Sort field", example = "visitDate")
            @RequestParam(defaultValue = "visitDate") String sortBy,
            
            @Parameter(description = "Sort direction (asc/desc)", example = "desc")
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        log.info("Searching OPD receipts with criteria");
        Page<OpdReceiptDetailsDto> receipts = receiptDetailsService.searchReceipts(
                receiptNo, patientId, doctorId, departmentId, visitDateFrom, visitDateTo, 
                paymentStatus, page, size, sortBy, sortDir);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "Search completed successfully", "/api/opd/receipts/search"));
    }

    @GetMapping("/quick-search")
    @Operation(summary = "Quick search OPD receipts", description = "Quick search OPD receipts by receipt number or patient name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Quick search completed successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> quickSearch(
            @Parameter(description = "Search term", required = true)
            @RequestParam String searchTerm) {
        
        log.info("Quick searching OPD receipts with term: {}", searchTerm);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.quickSearch(searchTerm);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "Quick search completed successfully", "/api/opd/receipts/quick-search"));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get OPD receipts by patient", description = "Retrieves OPD receipts for a specific patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipts retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> getReceiptsByPatient(
            @Parameter(description = "Patient ID", required = true)
            @PathVariable Integer patientId) {
        
        log.info("Fetching OPD receipts for patient ID: {}", patientId);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.getReceiptsByPatientId(patientId);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "OPD receipts retrieved successfully", "/api/opd/receipts/patient/" + patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "Get OPD receipts by doctor", description = "Retrieves OPD receipts for a specific doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipts retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> getReceiptsByDoctor(
            @Parameter(description = "Doctor ID", required = true)
            @PathVariable Integer doctorId) {
        
        log.info("Fetching OPD receipts for doctor ID: {}", doctorId);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.getReceiptsByDoctorId(doctorId);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "OPD receipts retrieved successfully", "/api/opd/receipts/doctor/" + doctorId));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get OPD receipts by department", description = "Retrieves OPD receipts for a specific department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipts retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> getReceiptsByDepartment(
            @Parameter(description = "Department ID", required = true)
            @PathVariable Integer departmentId) {
        
        log.info("Fetching OPD receipts for department ID: {}", departmentId);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.getReceiptsByDepartmentId(departmentId);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "OPD receipts retrieved successfully", "/api/opd/receipts/department/" + departmentId));
    }

    @GetMapping("/visit-date-range")
    @Operation(summary = "Get OPD receipts by visit date range", description = "Retrieves OPD receipts within a visit date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipts retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> getReceiptsByVisitDateRange(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDate startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDate endDate) {
        
        log.info("Fetching OPD receipts for visit date range: {} to {}", startDate, endDate);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.getReceiptsByVisitDateRange(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "OPD receipts retrieved successfully", "/api/opd/receipts/visit-date-range"));
    }

    @GetMapping("/payment-status/{status}")
    @Operation(summary = "Get OPD receipts by payment status", description = "Retrieves OPD receipts by payment status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipts retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> getReceiptsByPaymentStatus(
            @Parameter(description = "Payment status", required = true)
            @PathVariable com.hms.common.enums.PaymentStatusEnum status) {
        
        log.info("Fetching OPD receipts by payment status: {}", status);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.getReceiptsByPaymentStatus(status);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "OPD receipts retrieved successfully", "/api/opd/receipts/payment-status/" + status));
    }

    @GetMapping("/count/date/{date}")
    @Operation(summary = "Get OPD receipts count by date", description = "Returns count of OPD receipts for a specific date")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getReceiptsCountByDate(
            @Parameter(description = "Date", required = true)
            @PathVariable LocalDate date) {
        
        log.info("Counting OPD receipts for date: {}", date);
        long count = receiptDetailsService.getReceiptsCountByDate(date);
        
        return ResponseEntity.ok(ApiResponse.success(count, "OPD receipts count retrieved successfully", "/api/opd/receipts/count/date/" + date));
    }

    @GetMapping("/revenue")
    @Operation(summary = "Get total revenue", description = "Returns total revenue for a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Revenue calculated successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<BigDecimal>> getTotalRevenue(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDate startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDate endDate) {
        
        log.info("Calculating total revenue for date range: {} to {}", startDate, endDate);
        BigDecimal revenue = receiptDetailsService.getTotalRevenue(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(revenue, "Total revenue calculated successfully", "/api/opd/receipts/revenue"));
    }

    @GetMapping("/unpaid")
    @Operation(summary = "Get unpaid OPD receipts", description = "Retrieves unpaid OPD receipts older than cutoff date")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Unpaid receipts retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<OpdReceiptDetailsDto>>> getUnpaidReceipts(
            @Parameter(description = "Cutoff date", required = true)
            @RequestParam LocalDate cutoffDate) {
        
        log.info("Fetching unpaid OPD receipts older than: {}", cutoffDate);
        List<OpdReceiptDetailsDto> receipts = receiptDetailsService.getUnpaidReceiptsOlderThan(cutoffDate);
        
        return ResponseEntity.ok(ApiResponse.success(receipts, "Unpaid receipts retrieved successfully", "/api/opd/receipts/unpaid"));
    }

    @GetMapping("/statistics/doctor-wise")
    @Operation(summary = "Get doctor-wise statistics", description = "Returns doctor-wise statistics for a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Statistics retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<Object[]>>> getDoctorWiseStatistics(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDate startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDate endDate) {
        
        log.info("Getting doctor-wise statistics for date range: {} to {}", startDate, endDate);
        List<Object[]> statistics = receiptDetailsService.getDoctorWiseStatistics(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(statistics, "Doctor-wise statistics retrieved successfully", "/api/opd/receipts/statistics/doctor-wise"));
    }

    @GetMapping("/statistics/department-wise")
    @Operation(summary = "Get department-wise statistics", description = "Returns department-wise statistics for a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Statistics retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<Object[]>>> getDepartmentWiseStatistics(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDate startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDate endDate) {
        
        log.info("Getting department-wise statistics for date range: {} to {}", startDate, endDate);
        List<Object[]> statistics = receiptDetailsService.getDepartmentWiseStatistics(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(statistics, "Department-wise statistics retrieved successfully", "/api/opd/receipts/statistics/department-wise"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update OPD receipt", description = "Updates OPD receipt details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipt updated successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "OPD receipt not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "OPD receipt data conflict")
    })
    public ResponseEntity<ApiResponse<OpdReceiptDetailsDto>> updateReceipt(
            @Parameter(description = "OPD receipt ID", required = true)
            @PathVariable Long id,
            
            @Valid @RequestBody OpdReceiptDetailsDto receiptDetailsDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Updating OPD receipt with ID: {} by user: {}", id, userId);
        OpdReceiptDetailsDto updatedReceipt = receiptDetailsService.updateReceipt(id, receiptDetailsDto, userId);
        
        return ResponseEntity.ok(ApiResponse.success(updatedReceipt, "OPD receipt updated successfully", "/api/opd/receipts/" + id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete OPD receipt", description = "Deletes an OPD receipt")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "OPD receipt deleted successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "OPD receipt not found")
    })
    public ResponseEntity<ApiResponse<Void>> deleteReceipt(
            @Parameter(description = "OPD receipt ID", required = true)
            @PathVariable Long id) {
        
        log.info("Deleting OPD receipt with ID: {}", id);
        receiptDetailsService.deleteReceipt(id);
        
        return ResponseEntity.ok(ApiResponse.success(null, "OPD receipt deleted successfully", "/api/opd/receipts/" + id));
    }
}
