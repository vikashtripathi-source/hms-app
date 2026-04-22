package com.hms.opd.entity;

import com.hms.common.entity.BaseEntity;
import com.hms.common.enums.PaymentModeEnum;
import com.hms.common.enums.PaymentStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "opd_receipt_details", schema = "th_hms_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "OPD Receipt Details entity")
public class OpdReceiptDetails extends BaseEntity {

    @Column(name = "receipt_no", unique = true, nullable = false, length = 30)
    @Schema(description = "Receipt number", example = "OPD-2024-001")
    private String receiptNo;

    @Column(name = "patient_id", nullable = false)
    @Schema(description = "Patient ID", example = "1")
    private Integer patientId;

    @Column(name = "doctor_id", nullable = false)
    @Schema(description = "Doctor ID", example = "1")
    private Integer doctorId;

    @Column(name = "department_id", nullable = false)
    @Schema(description = "Department ID", example = "1")
    private Integer departmentId;

    @Column(name = "visit_date", nullable = false)
    @Schema(description = "Visit date", example = "2024-04-21")
    private LocalDate visitDate;

    @Column(name = "visit_time", nullable = false)
    @Schema(description = "Visit time", example = "10:30:00")
    private LocalTime visitTime;

    @Column(name = "token_number")
    @Schema(description = "Token number", example = "15")
    private Integer tokenNumber;

    @Column(name = "consultation_fee", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Consultation fee", example = "500.00")
    private BigDecimal consultationFee;

    @Column(name = "discount_amount", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Discount amount", example = "50.00")
    private BigDecimal discountAmount;

    @Column(name = "tax_amount", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Tax amount", example = "45.00")
    private BigDecimal taxAmount;

    @Column(name = "net_amount", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Net amount", example = "495.00")
    private BigDecimal netAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode")
    @Schema(description = "Payment mode", example = "CASH")
    private PaymentModeEnum paymentMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    @Schema(description = "Payment status", example = "PAID")
    private PaymentStatusEnum paymentStatus;

    @Column(name = "payment_ref", length = 60)
    @Schema(description = "Payment reference", example = "TXN123456789")
    private String paymentRef;

    @Column(name = "payment_date")
    @Schema(description = "Payment date", example = "2024-04-21T10:35:00")
    private java.time.LocalDateTime paymentDate;

    @Column(name = "notes", columnDefinition = "TEXT")
    @Schema(description = "Additional notes", example = "Follow-up required after 2 weeks")
    private String notes;
}
