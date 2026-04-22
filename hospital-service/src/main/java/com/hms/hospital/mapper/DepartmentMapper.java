package com.hms.hospital.mapper;

import com.hms.hospital.dto.DepartmentCreateDto;
import com.hms.hospital.dto.DepartmentDto;
import com.hms.hospital.dto.DepartmentUpdateDto;
import com.hms.hospital.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    DepartmentMapper INSTANCE = Mappers.getMapper(DepartmentMapper.class);

    DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    Department toEntity(DepartmentCreateDto departmentCreateDto);

    @Mapping(target = "createdOn", expression = "java(department.getCreatedOn() != null ? department.getCreatedOn().format(DATE_TIME_FORMATTER) : null)")
    @Mapping(target = "modifiedOn", expression = "java(department.getModifiedOn() != null ? department.getModifiedOn().format(DATE_TIME_FORMATTER) : null)")
    DepartmentDto toDto(Department department);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "active", ignore = true)
    void updateEntityFromDto(DepartmentUpdateDto departmentUpdateDto, @MappingTarget Department department);
}
