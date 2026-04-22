package com.hms.staff.repository;

import com.hms.staff.entity.Staff;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByUuid(String uuid);

    boolean existsByUuid(String uuid);

    Optional<Staff> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Staff> findByPhonePrimary(String phonePrimary);

    List<Staff> findByRoleId(Integer roleId);

    List<Staff> findByDepartmentId(Integer departmentId);

    List<Staff> findByEmploymentStatus(String employmentStatus);

    @Query("SELECT s FROM Staff s WHERE " +
           "(:firstName IS NULL OR LOWER(s.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))) AND " +
           "(:lastName IS NULL OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))) AND " +
           "(:email IS NULL OR LOWER(s.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
           "(:phone IS NULL OR s.phonePrimary = :phone OR s.phoneSecondary = :phone) AND " +
           "(:roleId IS NULL OR s.roleId = :roleId) AND " +
           "(:departmentId IS NULL OR s.departmentId = :departmentId) AND " +
           "(:employmentStatus IS NULL OR s.employmentStatus = :employmentStatus)")
    Page<Staff> searchStaff(@Param("firstName") String firstName,
                            @Param("lastName") String lastName,
                            @Param("email") String email,
                            @Param("phone") String phone,
                            @Param("roleId") Integer roleId,
                            @Param("departmentId") Integer departmentId,
                            @Param("employmentStatus") String employmentStatus,
                            Pageable pageable);

    @Query("SELECT s FROM Staff s WHERE " +
           "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(s.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "s.phonePrimary LIKE CONCAT('%', :searchTerm, '%') OR " +
           "s.uuid LIKE CONCAT('%', :searchTerm, '%')")
    List<Staff> quickSearch(@Param("searchTerm") String searchTerm);

    @Query("SELECT COUNT(s) FROM Staff s WHERE s.active = true AND s.employmentStatus = 'Active'")
    long countActiveStaff();

    @Query("SELECT s FROM Staff s WHERE " +
           "s.dateOfJoining BETWEEN :startDate AND :endDate")
    List<Staff> findStaffByJoiningDateRange(@Param("startDate") java.time.LocalDate startDate,
                                           @Param("endDate") java.time.LocalDate endDate);

    @Query("SELECT s FROM Staff s WHERE " +
           "s.roleId = :roleId AND s.departmentId = :departmentId AND s.active = true")
    List<Staff> findStaffByRoleAndDepartment(@Param("roleId") Integer roleId,
                                           @Param("departmentId") Integer departmentId);
}
