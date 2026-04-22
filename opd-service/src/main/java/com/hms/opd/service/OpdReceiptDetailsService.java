package com.hms.opd.service;

import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.opd.dto.OpdReceiptDetailsDto;
import com.hms.opd.entity.OpdReceiptDetails;
import com.hms.opd.mapper.OpdReceiptDetailsMapper;
import com.hms.opd.repository.OpdReceiptDetailsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OpdReceiptDetailsService {

    private final OpdReceiptDetailsRepository receiptDetailsRepository;
    private final OpdReceiptDetailsMapper receiptDetailsMapper;

    public OpdReceiptDetailsDto createReceipt(OpdReceiptDetailsDto receiptDetailsDto, String createdBy) {
        log.info("Creating new OPD receipt with receipt number: {}", receiptDetailsDto.getReceiptNo());
        
        if (receiptDetailsRepository.existsByReceiptNo(receiptDetailsDto.getReceiptNo())) {
            throw new BusinessException("OPD receipt with number " + receiptDetailsDto.getReceiptNo() + " already exists");
        }

        // Calculate net amount if not provided
        if (receiptDetailsDto.getNetAmount() == null) {
            BigDecimal consultationFee = receiptDetailsDto.getConsultationFee() != null ? receiptDetailsDto.getConsultationFee() : BigDecimal.ZERO;
            BigDecimal discountAmount = receiptDetailsDto.getDiscountAmount() != null ? receiptDetailsDto.getDiscountAmount() : BigDecimal.ZERO;
            BigDecimal taxAmount = receiptDetailsDto.getTaxAmount() != null ? receiptDetailsDto.getTaxAmount() : BigDecimal.ZERO;
            BigDecimal netAmount = consultationFee.subtract(discountAmount).add(taxAmount);
            receiptDetailsDto.setNetAmount(netAmount);
        }

        OpdReceiptDetails receiptDetails = receiptDetailsMapper.toEntity(receiptDetailsDto);
        receiptDetails.setCreatedBy(createdBy);

        OpdReceiptDetails savedReceipt = receiptDetailsRepository.save(receiptDetails);
        log.info("OPD receipt created successfully with ID: {}", savedReceipt.getId());
        
        return receiptDetailsMapper.toDto(savedReceipt);
    }

    @Transactional(readOnly = true)
    public OpdReceiptDetailsDto getReceiptById(Long id) {
        log.info("Fetching OPD receipt with ID: {}", id);
        
        OpdReceiptDetails receiptDetails = receiptDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OPD Receipt", "id", id));
                
        return receiptDetailsMapper.toDto(receiptDetails);
    }

    @Transactional(readOnly = true)
    public OpdReceiptDetailsDto getReceiptByReceiptNo(String receiptNo) {
        log.info("Fetching OPD receipt with receipt number: {}", receiptNo);
        
        OpdReceiptDetails receiptDetails = receiptDetailsRepository.findByReceiptNo(receiptNo)
                .orElseThrow(() -> new ResourceNotFoundException("OPD Receipt", "receiptNo", receiptNo));
                
        return receiptDetailsMapper.toDto(receiptDetails);
    }

    @Transactional(readOnly = true)
    public Page<OpdReceiptDetailsDto> searchReceipts(String receiptNo, Integer patientId, Integer doctorId, 
                                                     Integer departmentId, LocalDate visitDateFrom, LocalDate visitDateTo,
                                                     com.hms.common.enums.PaymentStatusEnum paymentStatus,
                                                     int page, int size, String sortBy, String sortDir) {
        log.info("Searching OPD receipts with criteria - receiptNo: {}, patientId: {}, doctorId: {}, departmentId: {}, visitDateFrom: {}, visitDateTo: {}, paymentStatus: {}", 
                receiptNo, patientId, doctorId, departmentId, visitDateFrom, visitDateTo, paymentStatus);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<OpdReceiptDetails> receipts = receiptDetailsRepository.searchReceipts(
                receiptNo, patientId, doctorId, departmentId, visitDateFrom, visitDateTo, paymentStatus, pageable);
        
        return receipts.map(receiptDetailsMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> quickSearch(String searchTerm) {
        log.info("Quick searching OPD receipts with term: {}", searchTerm);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.quickSearch(searchTerm);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> getReceiptsByPatientId(Integer patientId) {
        log.info("Fetching OPD receipts for patient ID: {}", patientId);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.findByPatientId(patientId);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> getReceiptsByDoctorId(Integer doctorId) {
        log.info("Fetching OPD receipts for doctor ID: {}", doctorId);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.findByDoctorId(doctorId);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> getReceiptsByDepartmentId(Integer departmentId) {
        log.info("Fetching OPD receipts for department ID: {}", departmentId);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.findByDepartmentId(departmentId);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> getReceiptsByVisitDateRange(LocalDate startDate, LocalDate endDate) {
        log.info("Fetching OPD receipts for visit date range: {} to {}", startDate, endDate);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.findByVisitDateBetween(startDate, endDate);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> getReceiptsByPaymentStatus(com.hms.common.enums.PaymentStatusEnum paymentStatus) {
        log.info("Fetching OPD receipts by payment status: {}", paymentStatus);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.findByPaymentStatus(paymentStatus);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public long getReceiptsCountByDate(LocalDate date) {
        log.info("Counting OPD receipts for date: {}", date);
        
        return receiptDetailsRepository.countByVisitDate(date);
    }

    @Transactional(readOnly = true)
    public BigDecimal getTotalRevenue(LocalDate startDate, LocalDate endDate) {
        log.info("Calculating total revenue for date range: {} to {}", startDate, endDate);
        
        BigDecimal totalRevenue = receiptDetailsRepository.calculateTotalRevenue(startDate, endDate);
        
        return totalRevenue != null ? totalRevenue : BigDecimal.ZERO;
    }

    @Transactional(readOnly = true)
    public List<OpdReceiptDetailsDto> getUnpaidReceiptsOlderThan(LocalDate cutoffDate) {
        log.info("Fetching unpaid OPD receipts older than: {}", cutoffDate);
        
        List<OpdReceiptDetails> receipts = receiptDetailsRepository.findUnpaidReceiptsOlderThan(cutoffDate);
        
        return receipts.stream()
                .map(receiptDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Object[]> getDoctorWiseStatistics(LocalDate startDate, LocalDate endDate) {
        log.info("Getting doctor-wise statistics for date range: {} to {}", startDate, endDate);
        
        return receiptDetailsRepository.getDoctorWiseStatistics(startDate, endDate);
    }

    @Transactional(readOnly = true)
    public List<Object[]> getDepartmentWiseStatistics(LocalDate startDate, LocalDate endDate) {
        log.info("Getting department-wise statistics for date range: {} to {}", startDate, endDate);
        
        return receiptDetailsRepository.getDepartmentWiseStatistics(startDate, endDate);
    }

    public OpdReceiptDetailsDto updateReceipt(Long id, OpdReceiptDetailsDto receiptDetailsDto, String modifiedBy) {
        log.info("Updating OPD receipt with ID: {}", id);
        
        OpdReceiptDetails existingReceipt = receiptDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OPD Receipt", "id", id));

        if (!existingReceipt.getReceiptNo().equals(receiptDetailsDto.getReceiptNo()) && 
            receiptDetailsRepository.existsByReceiptNo(receiptDetailsDto.getReceiptNo())) {
            throw new BusinessException("OPD receipt with number " + receiptDetailsDto.getReceiptNo() + " already exists");
        }

        // Recalculate net amount if consultation fee, discount, or tax changed
        if (receiptDetailsDto.getConsultationFee() != null || receiptDetailsDto.getDiscountAmount() != null || 
            receiptDetailsDto.getTaxAmount() != null) {
            BigDecimal consultationFee = receiptDetailsDto.getConsultationFee() != null ? 
                    receiptDetailsDto.getConsultationFee() : existingReceipt.getConsultationFee();
            BigDecimal discountAmount = receiptDetailsDto.getDiscountAmount() != null ? 
                    receiptDetailsDto.getDiscountAmount() : existingReceipt.getDiscountAmount();
            BigDecimal taxAmount = receiptDetailsDto.getTaxAmount() != null ? 
                    receiptDetailsDto.getTaxAmount() : existingReceipt.getTaxAmount();
            BigDecimal netAmount = consultationFee.subtract(discountAmount).add(taxAmount);
            receiptDetailsDto.setNetAmount(netAmount);
        }

        receiptDetailsMapper.updateEntityFromDto(receiptDetailsDto, existingReceipt);
        existingReceipt.setModifiedBy(modifiedBy);

        OpdReceiptDetails updatedReceipt = receiptDetailsRepository.save(existingReceipt);
        log.info("OPD receipt updated successfully with ID: {}", updatedReceipt.getId());
        
        return receiptDetailsMapper.toDto(updatedReceipt);
    }

    public void deleteReceipt(Long id) {
        log.info("Deleting OPD receipt with ID: {}", id);
        
        OpdReceiptDetails receiptDetails = receiptDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OPD Receipt", "id", id));
                
        receiptDetailsRepository.delete(receiptDetails);
        
        log.info("OPD receipt deleted successfully with ID: {}", id);
    }
}
