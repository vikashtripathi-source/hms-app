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
@Table(name = "department", schema = "th_hms_db", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = "dept_name"),
           @UniqueConstraint(columnNames = "dept_code")
       })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Department entity")
public class Department extends BaseEntity {

    @Column(name = "dept_name", nullable = false, length = 150)
    @Schema(description = "Department name", example = "Cardiology")
    private String deptName;

    @Column(name = "dept_code", nullable = false, length = 20, unique = true)
    @Schema(description = "Department code", example = "CARD")
    private String deptCode;
}
