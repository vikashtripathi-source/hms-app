package com.hms.hospital.repository;

import com.hms.hospital.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByDeptName(String deptName);

    Optional<Department> findByDeptCode(String deptCode);

    boolean existsByDeptName(String deptName);

    boolean existsByDeptCode(String deptCode);

    @Query("SELECT d FROM Department d WHERE d.deptName ILIKE %:name% OR d.deptCode ILIKE %:code%")
    java.util.List<Department> findByNameOrCodeContaining(@Param("name") String name, @Param("code") String code);

    @Query("SELECT CASE WHEN COUNT(d) > 0 THEN true ELSE false END FROM Department d WHERE d.deptName = :name AND d.id != :id")
    boolean existsByDeptNameAndIdNot(@Param("name") String deptName, @Param("id") Long id);

    @Query("SELECT CASE WHEN COUNT(d) > 0 THEN true ELSE false END FROM Department d WHERE d.deptCode = :code AND d.id != :id")
    boolean existsByDeptCodeAndIdNot(@Param("code") String deptCode, @Param("id") Long id);
}
