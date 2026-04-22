package com.hms.it.repository;

import com.hms.it.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {

    Optional<Permission> findByCode(String code);

    boolean existsByCode(String code);

    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Permission p WHERE p.code = :code AND p.id != :id")
    boolean existsByCodeAndIdNot(@Param("code") String code, @Param("id") Long id);

    @Query("SELECT p FROM Permission p WHERE p.code ILIKE %:code%")
    java.util.List<Permission> findByCodeContaining(@Param("code") String code);

    @Query("SELECT p FROM Permission p WHERE p.description ILIKE %:description%")
    java.util.List<Permission> findByDescriptionContaining(@Param("description") String description);

    @Query("SELECT COUNT(p) FROM Permission p")
    Long countAllPermissions();
}
