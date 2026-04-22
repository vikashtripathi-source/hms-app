package com.hms.hospital.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ward_details", schema = "th_hms_db", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = "ward_number")
       })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Ward Details entity")
public class WardDetails extends BaseEntity {

    @Column(name = "ward_number", unique = true, nullable = false, length = 20)
    @Schema(description = "Ward number", example = "W001")
    private String wardNumber;

    @Column(name = "ward_name", length = 100)
    @Schema(description = "Ward name", example = "General Ward")
    private String wardName;

    @Enumerated(EnumType.STRING)
    @Column(name = "ward_type", nullable = false)
    @Schema(description = "Ward type", example = "GENERAL")
    private WardTypeEnum wardType;

    @Column(name = "floor_number")
    @Schema(description = "Floor number", example = "2")
    private Short floorNumber;

    @Column(name = "wing", length = 50)
    @Schema(description = "Wing", example = "North")
    private String wing;

    @Column(name = "total_beds", nullable = false)
    @Schema(description = "Total number of beds", example = "20")
    private Integer totalBeds;

    @Column(name = "is_ac", nullable = false)
    @Schema(description = "Air conditioning status", example = "false")
    private Boolean isAc = false;

    @Column(name = "has_attached_bath", nullable = false)
    @Schema(description = "Attached bathroom status", example = "true")
    private Boolean hasAttachedBath = false;

    @Column(name = "notes", columnDefinition = "TEXT")
    @Schema(description = "Additional notes", example = "Near emergency exit")
    private String notes;

    @Column(name = "active", nullable = false)
    @Schema(description = "Active status", example = "true")
    private Boolean active = true;

    public enum WardTypeEnum {
        GENERAL, PRIVATE, SEMI_PRIVATE, ICU, ICCU, NICU, PICU, MATERNITY, ISOLATION, DELUXE, VIP
    }
}
