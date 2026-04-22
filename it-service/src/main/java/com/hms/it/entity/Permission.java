package com.hms.it.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "permissions", schema = "th_hms_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Permission entity for fine-grained access control")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false, length = 128)
    @Schema(description = "Permission code", example = "USER_CREATE")
    private String code;

    @Column(name = "description", length = 512)
    @Schema(description = "Permission description", example = "Create new users")
    private String description;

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

    @ManyToMany(mappedBy = "permissions", fetch = FetchType.LAZY)
    @Builder.Default
    @Schema(description = "Roles with this permission")
    private Set<Role> roles = new HashSet<>();

    @OneToMany(mappedBy = "permission", fetch = FetchType.LAZY)
    @Builder.Default
    @Schema(description = "User permission overrides")
    private Set<UserPermissionOverride> userPermissionOverrides = new HashSet<>();
}
