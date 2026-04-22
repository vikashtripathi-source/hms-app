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
@Table(name = "access_groups", schema = "th_hms_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Access Group entity for role-based access control")
public class AccessGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", unique = true, nullable = false, length = 128)
    @Schema(description = "Access group name", example = "DOCTORS")
    private String name;

    @Column(name = "description", length = 512)
    @Schema(description = "Access group description", example = "All medical doctors")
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
        name = "access_group_roles",
        schema = "th_hms_db",
        joinColumns = @JoinColumn(name = "access_group_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    @Schema(description = "Roles in this access group")
    private Set<Role> roles = new HashSet<>();

    @ManyToMany(mappedBy = "accessGroups", fetch = FetchType.LAZY)
    @Builder.Default
    @Schema(description = "Users in this access group")
    private Set<User> users = new HashSet<>();
}
