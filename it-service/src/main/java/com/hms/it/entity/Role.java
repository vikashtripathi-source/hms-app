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
@Table(name = "roles", schema = "th_hms_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Role entity for authorization")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", unique = true, nullable = false, length = 64)
    @Schema(description = "Role name", example = "ADMIN")
    private String name;

    @Column(name = "description", length = 512)
    @Schema(description = "Role description", example = "System administrator with full access")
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

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "role_permissions",
        schema = "th_hms_db",
        joinColumns = @JoinColumn(name = "role_id"),
        inverseJoinColumns = @JoinColumn(name = "permission_id")
    )
    @Builder.Default
    @Schema(description = "Role permissions")
    private Set<Permission> permissions = new HashSet<>();

    @ManyToMany(mappedBy = "roles", fetch = FetchType.LAZY)
    @Builder.Default
    @Schema(description = "Users with this role")
    private Set<User> users = new HashSet<>();

    @ManyToMany(mappedBy = "roles", fetch = FetchType.LAZY)
    @Builder.Default
    @Schema(description = "Access groups with this role")
    private Set<AccessGroup> accessGroups = new HashSet<>();
}
