package com.hms.it.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_permission_overrides", schema = "th_hms_db",
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"user_id", "permission_id"})
       })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User Permission Override entity for individual permission management")
public class UserPermissionOverride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @Schema(description = "User")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_id", nullable = false)
    @Schema(description = "Permission")
    private Permission permission;

    @Column(name = "grant_type", nullable = false, length = 16)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Grant type", example = "GRANT")
    private GrantType grantType;

    @Column(name = "created_on")
    @Schema(description = "Creation timestamp", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Column(name = "updated_on")
    @Schema(description = "Last update timestamp", example = "2023-01-02T10:00:00")
    private LocalDateTime updatedOn;

    @Column(name = "created_by", length = 255)
    @Schema(description = "Created by user", example = "admin")
    private String createdBy;

    @Column(name = "updated_by", length = 255)
    @Schema(description = "Last updated by user", example = "admin")
    private String updatedBy;

    public enum GrantType {
        GRANT, REVOKE
    }
}
