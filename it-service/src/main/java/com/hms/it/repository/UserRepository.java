package com.hms.it.repository;

import com.hms.it.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = :roleName")
    java.util.List<User> findByRoleName(@Param("roleName") String roleName);

    @Query("SELECT u FROM User u JOIN u.accessGroups ag WHERE ag.name = :groupName")
    java.util.List<User> findByAccessGroupName(@Param("groupName") String groupName);

    @Query("SELECT u FROM User u WHERE u.active = true")
    java.util.List<User> findActiveUsers();

    @Query("SELECT u FROM User u WHERE u.active = false")
    java.util.List<User> findInactiveUsers();

    @Query("SELECT u FROM User u WHERE u.email ILIKE %:email%")
    java.util.List<User> findByEmailContaining(@Param("email") String email);

    @Query("SELECT DISTINCT p.code FROM User u JOIN u.roles r JOIN r.permissions p WHERE u.id = :userId AND u.active = true")
    Set<String> getUserPermissions(@Param("userId") Long userId);

    @Query("SELECT DISTINCT r.name FROM User u JOIN u.roles r WHERE u.id = :userId AND u.active = true")
    Set<String> getUserRoles(@Param("userId") Long userId);

    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.email = :email AND u.id != :id")
    boolean existsByEmailAndIdNot(@Param("email") String email, @Param("id") Long id);

    @Query("SELECT COUNT(u) FROM User u WHERE u.active = true")
    Long countActiveUsers();

    @Query("SELECT COUNT(u) FROM User u WHERE u.active = false")
    Long countInactiveUsers();
}
