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
@Table(name = "bed_details", schema = "th_hms_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Bed Details entity")
public class BedDetails extends BaseEntity {

    @Column(name = "ward_room_id", nullable = false)
    @Schema(description = "Ward room ID", example = "1")
    private Integer wardRoomId;

    @Column(name = "bed_number", nullable = false, length = 20)
    @Schema(description = "Bed number", example = "B001")
    private String bedNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "bed_status", nullable = false)
    @Schema(description = "Bed status", example = "AVAILABLE")
    private BedStatusEnum bedStatus = BedStatusEnum.AVAILABLE;

    @Column(name = "is_active", nullable = false)
    @Schema(description = "Active status", example = "true")
    private Boolean isActive = true;

    public enum BedStatusEnum {
        AVAILABLE, OCCUPIED, MAINTENANCE, RESERVED, CLEANING, OUT_OF_ORDER
    }
}
