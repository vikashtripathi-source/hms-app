package com.hms.opd.dto;

import com.hms.common.enums.PaymentModeEnum;
import com.hms.common.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "OPD Receipt Details Data Transfer Object")
public class OpdReceiptDetailsDto {

    @Schema(description = "Receipt ID", example = "1")
    private Long id;

    @NotBlank(message = "Receipt number is required")
    @Size(max = 30, message = "Receipt number must not exceed 30 characters")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "Receipt number should contain only uppercase letters, numbers, and hyphens")
    @Schema(description = "Receipt number", example = "OPD-2024-001")
    private String receiptNo;

    @NotNull(message = "Patient ID is required")
    @Positive(message = "Patient ID must be positive")
    @Schema(description = "Patient ID", example = "1")
    private Integer patientId;

    @NotNull(message = "Doctor ID is required")
    @Positive(message = "Doctor ID must be positive")
    @Schema(description = "Doctor ID", example = "1")
    private Integer doctorId;

    @NotNull(message = "Department ID is required")
    @Positive(message = "Department ID must be positive")
    @Schema(description = "Department ID", example = "1")
    private Integer departmentId;

    @NotNull(message = "Visit date is required")
    @PastOrPresent(message = "Visit date must be in the past or present")
    @Schema(description = "Visit date", example = "2024-04-21")
    private LocalDate visitDate;

    @NotNull(message = "Visit time is required")
    @Schema(description = "Visit time", example = "10:30:00")
    private LocalTime visitTime;

    @Positive(message = "Token number must be positive")
    @Schema(description = "Token number", example = "15")
    private Integer tokenNumber;

    @NotNull(message = "Consultation fee is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Consultation fee must be positive")
    @Digits(integer = 8, fraction = 2, message = "Consultation fee must have maximum 2 decimal places")
    @Schema(description = "Consultation fee", example = "500.00")
    private BigDecimal consultationFee;

    @NotNull(message = "Discount amount is required")
    @DecimalMin(value = "0.0", message = "Discount amount must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Discount amount must have maximum 2 decimal places")
    @Schema(description = "Discount amount", example = "50.00")
    private BigDecimal discountAmount;

    @NotNull(message = "Tax amount is required")
    @DecimalMin(value = "0.0", message = "Tax amount must be non-negative")
    @Digits(integer = 8, fraction = 2, message = "Tax amount must have maximum 2 decimal places")
    @Schema(description = "Tax amount", example = "45.00")
    private BigDecimal taxAmount;

    @NotNull(message = "Net amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Net amount must be positive")
    @Digits(integer = 8, fraction = 2, message = "Net amount must have maximum 2 decimal places")
    @Schema(description = "Net amount", example = "495.00")
    private BigDecimal netAmount;

    @Schema(description = "Payment mode", example = "CASH")
    private PaymentModeEnum paymentMode;

    @NotNull(message = "Payment status is required")
    @Schema(description = "Payment status", example = "PAID")
    private PaymentStatusEnum paymentStatus;

    @Size(max = 60, message = "Payment reference must not exceed 60 characters")
    @Schema(description = "Payment reference", example = "TXN123456789")
    private String paymentRef;

    @Schema(description = "Payment date", example = "2024-04-21T10:35:00")
    private java.time.LocalDateTime paymentDate;

    @Size(max = 1000, message = "Notes must not exceed 1000 characters")
    @Schema(description = "Additional notes", example = "Follow-up required after 2 weeks")
    private String notes;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;
}
