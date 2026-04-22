package com.hms.it.repository;

import com.hms.it.entity.AccessGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccessGroupRepository extends JpaRepository<AccessGroup, Long> {

    Optional<AccessGroup> findByName(String name);

    boolean existsByName(String name);

    @Query("SELECT CASE WHEN COUNT(ag) > 0 THEN true ELSE false END FROM AccessGroup ag WHERE ag.name = :name AND ag.id != :id")
    boolean existsByNameAndIdNot(@Param("name") String name, @Param("id") Long id);

    @Query("SELECT ag FROM AccessGroup ag WHERE ag.name ILIKE %:name%")
    java.util.List<AccessGroup> findByNameContaining(@Param("name") String name);

    @Query("SELECT COUNT(ag) FROM AccessGroup ag")
    Long countAllAccessGroups();
}
