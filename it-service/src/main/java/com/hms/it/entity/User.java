package com.hms.it.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users", schema = "th_hms_db")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "User entity for authentication and authorization")
public class User extends BaseEntity {

    @Column(name = "email", unique = true, nullable = false, length = 255)
    @Schema(description = "User email address", example = "john.doe@hms.com")
    private String email;

    @Column(name = "password", nullable = false, length = 255)
    @Schema(description = "Encrypted password", example = "encrypted_password")
    private String password;

    
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "user_roles",
        schema = "th_hms_db",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )

    @Schema(description = "User roles")
    private Set<Role> roles = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "user_access_groups",
        schema = "th_hms_db",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "access_group_id")
    )
    @Schema(description = "User access groups")
    private Set<AccessGroup> accessGroups = new HashSet<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @Schema(description = "User permission overrides")
    private Set<UserPermissionOverride> permissionOverrides = new HashSet<>();
}
