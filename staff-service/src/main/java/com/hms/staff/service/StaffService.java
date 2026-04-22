package com.hms.staff.service;

import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.staff.dto.StaffDto;
import com.hms.staff.entity.Staff;
import com.hms.staff.mapper.StaffMapper;
import com.hms.staff.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class StaffService {

    private final StaffRepository staffRepository;
    private final StaffMapper staffMapper;
    private final PasswordEncoder passwordEncoder;

    public StaffDto createStaff(StaffDto staffDto, String createdBy) {
        log.info("Creating new staff member with UUID: {}", staffDto.getUuid());
        
        if (staffRepository.existsByUuid(staffDto.getUuid())) {
            throw new BusinessException("Staff with UUID " + staffDto.getUuid() + " already exists");
        }

        Optional<Staff> existingStaff = staffRepository.findByEmail(staffDto.getEmail());
        if (existingStaff.isPresent()) {
            throw new BusinessException("Staff with email " + staffDto.getEmail() + " already exists");
        }

        Optional<Staff> existingPhoneStaff = staffRepository.findByPhonePrimary(staffDto.getPhonePrimary());
        if (existingPhoneStaff.isPresent()) {
            throw new BusinessException("Staff with phone number " + staffDto.getPhonePrimary() + " already exists");
        }

        Staff staff = staffMapper.toEntity(staffDto);
        staff.setCreatedBy(createdBy);
        
        if (staff.getPassword() != null && !staff.getPassword().trim().isEmpty()) {
            staff.setPassword(passwordEncoder.encode(staff.getPassword()));
        }

        Staff savedStaff = staffRepository.save(staff);
        log.info("Staff created successfully with ID: {}", savedStaff.getId());
        
        return staffMapper.toDto(savedStaff);
    }

    @Transactional(readOnly = true)
    public StaffDto getStaffById(Long id) {
        log.info("Fetching staff with ID: {}", id);
        
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
                
        return staffMapper.toDto(staff);
    }

    @Transactional(readOnly = true)
    public StaffDto getStaffByUuid(String uuid) {
        log.info("Fetching staff with UUID: {}", uuid);
        
        Staff staff = staffRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "uuid", uuid));
                
        return staffMapper.toDto(staff);
    }

    @Transactional(readOnly = true)
    public Page<StaffDto> searchStaff(String firstName, String lastName, String email, String phone,
                                    Integer roleId, Integer departmentId, String employmentStatus,
                                    int page, int size, String sortBy, String sortDir) {
        log.info("Searching staff with criteria - firstName: {}, lastName: {}, email: {}, phone: {}, roleId: {}, departmentId: {}, employmentStatus: {}", 
                firstName, lastName, email, phone, roleId, departmentId, employmentStatus);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Staff> staff = staffRepository.searchStaff(firstName, lastName, email, phone, roleId, departmentId, employmentStatus, pageable);
        
        return staff.map(staffMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<StaffDto> quickSearch(String searchTerm) {
        log.info("Quick searching staff with term: {}", searchTerm);
        
        List<Staff> staff = staffRepository.quickSearch(searchTerm);
        
        return staff.stream()
                .map(staffMapper::toDto)
                .toList();
    }

    public StaffDto updateStaff(Long id, StaffDto staffDto, String modifiedBy) {
        log.info("Updating staff with ID: {}", id);
        
        Staff existingStaff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));

        if (!existingStaff.getUuid().equals(staffDto.getUuid()) && 
            staffRepository.existsByUuid(staffDto.getUuid())) {
            throw new BusinessException("Staff with UUID " + staffDto.getUuid() + " already exists");
        }

        if (!existingStaff.getEmail().equals(staffDto.getEmail())) {
            Optional<Staff> existingEmailStaff = staffRepository.findByEmail(staffDto.getEmail());
            if (existingEmailStaff.isPresent()) {
                throw new BusinessException("Staff with email " + staffDto.getEmail() + " already exists");
            }
        }

        if (!existingStaff.getPhonePrimary().equals(staffDto.getPhonePrimary())) {
            Optional<Staff> existingPhoneStaff = staffRepository.findByPhonePrimary(staffDto.getPhonePrimary());
            if (existingPhoneStaff.isPresent()) {
                throw new BusinessException("Staff with phone number " + staffDto.getPhonePrimary() + " already exists");
            }
        }

        staffMapper.updateEntityFromDto(staffDto, existingStaff);
        existingStaff.setModifiedBy(modifiedBy);
        
        if (staffDto.getPassword() != null && !staffDto.getPassword().trim().isEmpty()) {
            existingStaff.setPassword(passwordEncoder.encode(staffDto.getPassword()));
        }

        Staff updatedStaff = staffRepository.save(existingStaff);
        log.info("Staff updated successfully with ID: {}", updatedStaff.getId());
        
        return staffMapper.toDto(updatedStaff);
    }

    public void deleteStaff(Long id) {
        log.info("Deactivating staff with ID: {}", id);
        
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
                
        staff.setActive(false);
        staffRepository.save(staff);
        
        log.info("Staff deactivated successfully with ID: {}", id);
    }

    @Transactional(readOnly = true)
    public List<StaffDto> getStaffByRole(Integer roleId) {
        log.info("Fetching staff by role ID: {}", roleId);
        
        List<Staff> staff = staffRepository.findByRoleId(roleId);
        
        return staff.stream()
                .map(staffMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffDto> getStaffByDepartment(Integer departmentId) {
        log.info("Fetching staff by department ID: {}", departmentId);
        
        List<Staff> staff = staffRepository.findByDepartmentId(departmentId);
        
        return staff.stream()
                .map(staffMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffDto> getStaffByEmploymentStatus(String employmentStatus) {
        log.info("Fetching staff by employment status: {}", employmentStatus);
        
        List<Staff> staff = staffRepository.findByEmploymentStatus(employmentStatus);
        
        return staff.stream()
                .map(staffMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public long getActiveStaffCount() {
        log.info("Counting active staff");
        
        return staffRepository.countActiveStaff();
    }

    @Transactional(readOnly = true)
    public List<StaffDto> getStaffByJoiningDateRange(java.time.LocalDate startDate, java.time.LocalDate endDate) {
        log.info("Fetching staff by joining date range: {} to {}", startDate, endDate);
        
        List<Staff> staff = staffRepository.findStaffByJoiningDateRange(startDate, endDate);
        
        return staff.stream()
                .map(staffMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffDto> getStaffByRoleAndDepartment(Integer roleId, Integer departmentId) {
        log.info("Fetching staff by role ID: {} and department ID: {}", roleId, departmentId);
        
        List<Staff> staff = staffRepository.findStaffByRoleAndDepartment(roleId, departmentId);
        
        return staff.stream()
                .map(staffMapper::toDto)
                .toList();
    }
}
