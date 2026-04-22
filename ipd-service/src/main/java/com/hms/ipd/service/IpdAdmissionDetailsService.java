package com.hms.ipd.service;

import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.ipd.dto.IpdAdmissionDetailsDto;
import com.hms.ipd.entity.IpdAdmissionDetails;
import com.hms.ipd.mapper.IpdAdmissionDetailsMapper;
import com.hms.ipd.repository.IpdAdmissionDetailsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class IpdAdmissionDetailsService {

    private final IpdAdmissionDetailsRepository admissionDetailsRepository;
    private final IpdAdmissionDetailsMapper admissionDetailsMapper;

    public IpdAdmissionDetailsDto createAdmission(IpdAdmissionDetailsDto admissionDetailsDto, String createdBy) {
        log.info("Creating new IPD admission with admission number: {}", admissionDetailsDto.getAdmissionNo());
        
        if (admissionDetailsRepository.existsByAdmissionNo(admissionDetailsDto.getAdmissionNo())) {
            throw new BusinessException("IPD admission with number " + admissionDetailsDto.getAdmissionNo() + " already exists");
        }

        // Check if bed is available
        long currentOccupancy = admissionDetailsRepository.countCurrentOccupancyByBed(admissionDetailsDto.getBedId());
        if (currentOccupancy > 0) {
            throw new BusinessException("Bed is already occupied");
        }

        IpdAdmissionDetails admissionDetails = admissionDetailsMapper.toEntity(admissionDetailsDto);
        admissionDetails.setCreatedBy(createdBy);
        admissionDetails.setIpdStatus("Admitted");

        IpdAdmissionDetails savedAdmission = admissionDetailsRepository.save(admissionDetails);
        log.info("IPD admission created successfully with ID: {}", savedAdmission.getId());
        
        return admissionDetailsMapper.toDto(savedAdmission);
    }

    @Transactional(readOnly = true)
    public IpdAdmissionDetailsDto getAdmissionById(Long id) {
        log.info("Fetching IPD admission with ID: {}", id);
        
        IpdAdmissionDetails admissionDetails = admissionDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IPD Admission", "id", id));
                
        return admissionDetailsMapper.toDto(admissionDetails);
    }

    @Transactional(readOnly = true)
    public IpdAdmissionDetailsDto getAdmissionByAdmissionNo(String admissionNo) {
        log.info("Fetching IPD admission with admission number: {}", admissionNo);
        
        IpdAdmissionDetails admissionDetails = admissionDetailsRepository.findByAdmissionNo(admissionNo)
                .orElseThrow(() -> new ResourceNotFoundException("IPD Admission", "admissionNo", admissionNo));
                
        return admissionDetailsMapper.toDto(admissionDetails);
    }

    @Transactional(readOnly = true)
    public Page<IpdAdmissionDetailsDto> searchAdmissions(String admissionNo, Integer patientId, Integer admittingDoctorId, 
                                                        Integer departmentId, Integer bedId, Integer wardId, 
                                                        String ipdStatus, LocalDateTime admissionDateFrom, 
                                                        LocalDateTime admissionDateTo, LocalDateTime dischargeDateFrom, 
                                                        LocalDateTime dischargeDateTo, int page, int size, 
                                                        String sortBy, String sortDir) {
        log.info("Searching IPD admissions with criteria - admissionNo: {}, patientId: {}, admittingDoctorId: {}, departmentId: {}, bedId: {}, wardId: {}, ipdStatus: {}, admissionDateFrom: {}, admissionDateTo: {}, dischargeDateFrom: {}, dischargeDateTo: {}", 
                admissionNo, patientId, admittingDoctorId, departmentId, bedId, wardId, ipdStatus, admissionDateFrom, admissionDateTo, dischargeDateFrom, dischargeDateTo);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<IpdAdmissionDetails> admissions = admissionDetailsRepository.searchAdmissions(
                admissionNo, patientId, admittingDoctorId, departmentId, bedId, wardId, ipdStatus, 
                admissionDateFrom, admissionDateTo, dischargeDateFrom, dischargeDateTo, pageable);
        
        return admissions.map(admissionDetailsMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> quickSearch(String searchTerm) {
        log.info("Quick searching IPD admissions with term: {}", searchTerm);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.quickSearch(searchTerm);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByPatientId(Integer patientId) {
        log.info("Fetching IPD admissions for patient ID: {}", patientId);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByPatientId(patientId);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByDoctorId(Integer admittingDoctorId) {
        log.info("Fetching IPD admissions for doctor ID: {}", admittingDoctorId);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByAdmittingDoctorId(admittingDoctorId);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByDepartmentId(Integer departmentId) {
        log.info("Fetching IPD admissions for department ID: {}", departmentId);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByDepartmentId(departmentId);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByBedId(Integer bedId) {
        log.info("Fetching IPD admissions for bed ID: {}", bedId);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByBedId(bedId);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByWardId(Integer wardId) {
        log.info("Fetching IPD admissions for ward ID: {}", wardId);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByWardId(wardId);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByStatus(String ipdStatus) {
        log.info("Fetching IPD admissions by status: {}", ipdStatus);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByIpdStatus(ipdStatus);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByAdmissionDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Fetching IPD admissions for admission date range: {} to {}", startDate, endDate);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByAdmissionDateBetween(startDate, endDate);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getAdmissionsByDischargeDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Fetching IPD admissions for discharge date range: {} to {}", startDate, endDate);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findByDischargeDateBetween(startDate, endDate);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public long getAdmissionsCountByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Counting IPD admissions for date range: {} to {}", startDate, endDate);
        
        return admissionDetailsRepository.countByAdmissionDateRange(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public long getAdmissionsCountByStatus(String status) {
        log.info("Counting IPD admissions by status: {}", status);
        
        return admissionDetailsRepository.countByIpdStatus(status);
    }

    @Transactional(readOnly = true)
    public long getCurrentOccupancyByBed(Integer bedId) {
        log.info("Getting current occupancy for bed ID: {}", bedId);
        
        return admissionDetailsRepository.countCurrentOccupancyByBed(bedId);
    }

    @Transactional(readOnly = true)
    public long getCurrentOccupancyByWard(Integer wardId) {
        log.info("Getting current occupancy for ward ID: {}", wardId);
        
        return admissionDetailsRepository.countCurrentOccupancyByWard(wardId);
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getLongStayPatients(LocalDateTime cutoffDate) {
        log.info("Fetching long stay patients with cutoff date: {}", cutoffDate);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findLongStayPatients(cutoffDate);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Object[]> getDoctorWiseStatistics(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Getting doctor-wise statistics for date range: {} to {}", startDate, endDate);
        
        return admissionDetailsRepository.getDoctorWiseStatistics(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<Object[]> getDepartmentWiseStatistics(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Getting department-wise statistics for date range: {} to {}", startDate, endDate);
        
        return admissionDetailsRepository.getDepartmentWiseStatistics(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<IpdAdmissionDetailsDto> getDischargeablePatients(LocalDateTime cutoffDate) {
        log.info("Fetching dischargeable patients with cutoff date: {}", cutoffDate);
        
        List<IpdAdmissionDetails> admissions = admissionDetailsRepository.findDischargeablePatients(cutoffDate);
        
        return admissions.stream()
                .map(admissionDetailsMapper::toDto)
                .toList();
    }

    public IpdAdmissionDetailsDto updateAdmission(Long id, IpdAdmissionDetailsDto admissionDetailsDto, String modifiedBy) {
        log.info("Updating IPD admission with ID: {}", id);
        
        IpdAdmissionDetails existingAdmission = admissionDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IPD Admission", "id", id));

        if (!existingAdmission.getAdmissionNo().equals(admissionDetailsDto.getAdmissionNo()) && 
            admissionDetailsRepository.existsByAdmissionNo(admissionDetailsDto.getAdmissionNo())) {
            throw new BusinessException("IPD admission with number " + admissionDetailsDto.getAdmissionNo() + " already exists");
        }

        // If changing bed, check if new bed is available
        if (!existingAdmission.getBedId().equals(admissionDetailsDto.getBedId())) {
            long currentOccupancy = admissionDetailsRepository.countCurrentOccupancyByBed(admissionDetailsDto.getBedId());
            if (currentOccupancy > 0) {
                throw new BusinessException("New bed is already occupied");
            }
        }

        admissionDetailsMapper.updateEntityFromDto(admissionDetailsDto, existingAdmission);
        existingAdmission.setModifiedBy(modifiedBy);

        IpdAdmissionDetails updatedAdmission = admissionDetailsRepository.save(existingAdmission);
        log.info("IPD admission updated successfully with ID: {}", updatedAdmission.getId());
        
        return admissionDetailsMapper.toDto(updatedAdmission);
    }

    public IpdAdmissionDetailsDto dischargePatient(Long id, Integer dischargedBy, LocalDateTime dischargeDate) {
        log.info("Discharging patient with admission ID: {}", id);
        
        IpdAdmissionDetails admission = admissionDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IPD Admission", "id", id));

        if (!"Admitted".equals(admission.getIpdStatus())) {
            throw new BusinessException("Patient cannot be discharged. Current status: " + admission.getIpdStatus());
        }

        admission.setIpdStatus("Discharged");
        admission.setDischargedBy(dischargedBy);
        admission.setDischargeDate(dischargeDate);

        IpdAdmissionDetails updatedAdmission = admissionDetailsRepository.save(admission);
        log.info("Patient discharged successfully with admission ID: {}", updatedAdmission.getId());
        
        return admissionDetailsMapper.toDto(updatedAdmission);
    }

    public void deleteAdmission(Long id) {
        log.info("Deleting IPD admission with ID: {}", id);
        
        IpdAdmissionDetails admissionDetails = admissionDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IPD Admission", "id", id));
                
        admissionDetailsRepository.delete(admissionDetails);
        
        log.info("IPD admission deleted successfully with ID: {}", id);
    }
}
