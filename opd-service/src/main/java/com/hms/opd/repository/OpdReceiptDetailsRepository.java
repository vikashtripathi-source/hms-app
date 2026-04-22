package com.hms.opd.repository;

import com.hms.opd.entity.OpdReceiptDetails;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface OpdReceiptDetailsRepository extends JpaRepository<OpdReceiptDetails, Long> {

    Optional<OpdReceiptDetails> findByReceiptNo(String receiptNo);

    boolean existsByReceiptNo(String receiptNo);

    List<OpdReceiptDetails> findByPatientId(Integer patientId);

    List<OpdReceiptDetails> findByDoctorId(Integer doctorId);

    List<OpdReceiptDetails> findByDepartmentId(Integer departmentId);

    List<OpdReceiptDetails> findByVisitDateBetween(LocalDate startDate, LocalDate endDate);

    List<OpdReceiptDetails> findByPaymentStatus(com.hms.common.enums.PaymentStatusEnum paymentStatus);

    @Query("SELECT o FROM OpdReceiptDetails o WHERE " +
           "(:receiptNo IS NULL OR o.receiptNo LIKE CONCAT('%', :receiptNo, '%')) AND " +
           "(:patientId IS NULL OR o.patientId = :patientId) AND " +
           "(:doctorId IS NULL OR o.doctorId = :doctorId) AND " +
           "(:departmentId IS NULL OR o.departmentId = :departmentId) AND " +
           "(:visitDateFrom IS NULL OR o.visitDate >= :visitDateFrom) AND " +
           "(:visitDateTo IS NULL OR o.visitDate <= :visitDateTo) AND " +
           "(:paymentStatus IS NULL OR o.paymentStatus = :paymentStatus)")
    Page<OpdReceiptDetails> searchReceipts(@Param("receiptNo") String receiptNo,
                                          @Param("patientId") Integer patientId,
                                          @Param("doctorId") Integer doctorId,
                                          @Param("departmentId") Integer departmentId,
                                          @Param("visitDateFrom") LocalDate visitDateFrom,
                                          @Param("visitDateTo") LocalDate visitDateTo,
                                          @Param("paymentStatus") com.hms.common.enums.PaymentStatusEnum paymentStatus,
                                          Pageable pageable);

    @Query("SELECT COUNT(o) FROM OpdReceiptDetails o WHERE " +
           "o.visitDate = :date")
    long countByVisitDate(@Param("date") LocalDate date);

    @Query("SELECT SUM(o.netAmount) FROM OpdReceiptDetails o WHERE " +
           "o.visitDate BETWEEN :startDate AND :endDate AND " +
           "o.paymentStatus = 'PAID'")
    BigDecimal calculateTotalRevenue(@Param("startDate") LocalDate startDate,
                                 @Param("endDate") LocalDate endDate);

    @Query("SELECT o FROM OpdReceiptDetails o WHERE " +
           "o.paymentStatus = 'UNPAID' AND " +
           "o.visitDate < :cutoffDate")
    List<OpdReceiptDetails> findUnpaidReceiptsOlderThan(@Param("cutoffDate") LocalDate cutoffDate);

    @Query("SELECT o.doctorId, COUNT(o), SUM(o.netAmount) FROM OpdReceiptDetails o WHERE " +
           "o.visitDate BETWEEN :startDate AND :endDate " +
           "GROUP BY o.doctorId")
    List<Object[]> getDoctorWiseStatistics(@Param("startDate") LocalDate startDate,
                                         @Param("endDate") LocalDate endDate);

    @Query("SELECT o.departmentId, COUNT(o), SUM(o.netAmount) FROM OpdReceiptDetails o WHERE " +
           "o.visitDate BETWEEN :startDate AND :endDate " +
           "GROUP BY o.departmentId")
    List<Object[]> getDepartmentWiseStatistics(@Param("startDate") LocalDate startDate,
                                             @Param("endDate") LocalDate endDate);

    @Query("SELECT o FROM OpdReceiptDetails o WHERE " +
           "LOWER(o.receiptNo) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "CAST(o.patientId AS string) LIKE CONCAT('%', :searchTerm, '%')")
    List<OpdReceiptDetails> quickSearch(@Param("searchTerm") String searchTerm);
}
