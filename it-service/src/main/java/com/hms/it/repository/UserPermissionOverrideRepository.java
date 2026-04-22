package com.hms.it.repository;

import com.hms.it.entity.UserPermissionOverride;
import com.hms.it.entity.UserPermissionOverride.GrantType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserPermissionOverrideRepository extends JpaRepository<UserPermissionOverride, Long> {

    Optional<UserPermissionOverride> findByUserIdAndPermissionId(Long userId, Long permissionId);

    List<UserPermissionOverride> findByUserId(Long userId);

    List<UserPermissionOverride> findByPermissionId(Long permissionId);

    
    @Query("SELECT upo FROM UserPermissionOverride upo WHERE upo.user.id = :userId AND upo.permission.code = :permissionCode")
    Optional<UserPermissionOverride> findByUserIdAndPermissionCode(@Param("userId") Long userId, @Param("permissionCode") String permissionCode);

    @Query("SELECT upo FROM UserPermissionOverride upo WHERE upo.user.id = :userId AND upo.grantType = :grantType")
    List<UserPermissionOverride> findByUserIdAndGrantType(@Param("userId") Long userId, @Param("grantType") GrantType grantType);

    @Query("SELECT COUNT(upo) FROM UserPermissionOverride upo WHERE upo.user.id = :userId")
    Long countByUserId(@Param("userId") Long userId);
}
