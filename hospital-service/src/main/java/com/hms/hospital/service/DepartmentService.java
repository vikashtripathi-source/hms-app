package com.hms.hospital.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.hospital.dto.DepartmentCreateDto;
import com.hms.hospital.dto.DepartmentDto;
import com.hms.hospital.dto.DepartmentUpdateDto;
import com.hms.hospital.entity.Department;
import com.hms.hospital.mapper.DepartmentMapper;
import com.hms.hospital.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public ApiResponse<DepartmentDto> createDepartment(DepartmentCreateDto departmentCreateDto, String createdBy) {
        log.info("Creating new department: {}", departmentCreateDto.getDeptName());

        if (departmentRepository.existsByDeptName(departmentCreateDto.getDeptName())) {
            throw new BusinessException("Department with name '" + departmentCreateDto.getDeptName() + "' already exists");
        }

        if (departmentRepository.existsByDeptCode(departmentCreateDto.getDeptCode())) {
            throw new BusinessException("Department with code '" + departmentCreateDto.getDeptCode() + "' already exists");
        }

        Department department = departmentMapper.toEntity(departmentCreateDto);
        department.setCreatedBy(createdBy);

        Department savedDepartment = departmentRepository.save(department);
        DepartmentDto departmentDto = departmentMapper.toDto(savedDepartment);

        log.info("Department created successfully with ID: {}", savedDepartment.getId());
        return ApiResponse.success(departmentDto, "Department created successfully");
    }

    public ApiResponse<DepartmentDto> getDepartmentById(Long id) {
        log.info("Fetching department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + id));

        DepartmentDto departmentDto = departmentMapper.toDto(department);
        return ApiResponse.success(departmentDto, "Department fetched successfully");
    }

    public ApiResponse<DepartmentDto> getDepartmentByCode(String deptCode) {
        log.info("Fetching department with code: {}", deptCode);

        Department department = departmentRepository.findByDeptCode(deptCode)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with code: " + deptCode));

        DepartmentDto departmentDto = departmentMapper.toDto(department);
        return ApiResponse.success(departmentDto, "Department fetched successfully");
    }

    public ApiResponse<List<DepartmentDto>> getAllDepartments() {
        log.info("Fetching all departments");

        List<Department> departments = departmentRepository.findAll();
        List<DepartmentDto> departmentDtos = departments.stream()
                .map(departmentMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(departmentDtos, "Departments fetched successfully");
    }

    public ApiResponse<List<DepartmentDto>> getAllDepartment() {
        log.info("Fetching all departments");

        List<Department> departments = departmentRepository.findAll();
        List<DepartmentDto> departmentDtos = departments.stream()
                .map(departmentMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(departmentDtos, "Departments fetched successfully");
    }

    public ApiResponse<Page<DepartmentDto>> getAllDepartments(Pageable pageable) {
        log.info("Fetching all departments with pagination");

        Page<Department> departmentPage = departmentRepository.findAll(pageable);
        Page<DepartmentDto> departmentDtoPage = departmentPage.map(departmentMapper::toDto);

        return ApiResponse.success(departmentDtoPage, "Departments fetched successfully");
    }

    public ApiResponse<List<DepartmentDto>> searchDepartments(String keyword) {
        log.info("Searching departments with keyword: {}", keyword);

        List<Department> departments = departmentRepository.findByNameOrCodeContaining(keyword, keyword);
        List<DepartmentDto> departmentDtos = departments.stream()
                .map(departmentMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(departmentDtos, "Departments searched successfully");
    }

    public ApiResponse<DepartmentDto> updateDepartment(Long id, DepartmentUpdateDto departmentUpdateDto, String modifiedBy) {
        log.info("Updating department with ID: {}", id);

        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + id));

        if (!existingDepartment.getDeptName().equals(departmentUpdateDto.getDeptName()) &&
            departmentRepository.existsByDeptName(departmentUpdateDto.getDeptName())) {
            throw new BusinessException("Department with name '" + departmentUpdateDto.getDeptName() + "' already exists");
        }

        if (!existingDepartment.getDeptCode().equals(departmentUpdateDto.getDeptCode()) &&
            departmentRepository.existsByDeptCode(departmentUpdateDto.getDeptCode())) {
            throw new BusinessException("Department with code '" + departmentUpdateDto.getDeptCode() + "' already exists");
        }

        departmentMapper.updateEntityFromDto(departmentUpdateDto, existingDepartment);
        existingDepartment.setModifiedBy(modifiedBy);

        Department updatedDepartment = departmentRepository.save(existingDepartment);
        DepartmentDto departmentDto = departmentMapper.toDto(updatedDepartment);

        log.info("Department updated successfully with ID: {}", updatedDepartment.getId());
        return ApiResponse.success(departmentDto, "Department updated successfully");
    }

    public ApiResponse<Void> deleteDepartment(Long id) {
        log.info("Deleting department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + id));

        departmentRepository.delete(department);

        log.info("Department deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Department deleted successfully");
    }

    public ApiResponse<Void> softDeleteDepartment(Long id, String modifiedBy) {
        log.info("Soft deleting department with ID: {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + id));

        department.setActive(false);
        department.setModifiedBy(modifiedBy);

        departmentRepository.save(department);

        log.info("Department soft deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Department soft deleted successfully");
    }
}
