package com.hms.common.exception;

/**
 * Exception thrown for reception-related errors in HMS.
 * This includes appointment queue issues, walk-in patient registration errors, and front desk operations.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public class ReceptionException extends HMSException {

    // Error codes for reception exceptions
    public static final String APPOINTMENT_CONFLICT = "REC_001";
    public static final String QUEUE_FULL = "REC_002";
    public static final String PATIENT_NOT_FOUND = "REC_003";
    public static final String DOCTOR_NOT_AVAILABLE = "REC_004";
    public static final String DEPARTMENT_CLOSED = "REC_005";
    public static final String INVALID_QUEUE_NUMBER = "REC_006";
    public static final String WALK_IN_LIMIT_EXCEEDED = "REC_007";
    public static final String TRIAGE_REQUIRED = "REC_008";
    public static final String APPOINTMENT_CANCELLED = "REC_009";
    public static final String DUPLICATE_REGISTRATION = "REC_010";
    public static final String SCHEDULE_CONFLICT = "REC_011";
    public static final String PATIENT_ALREADY_IN_QUEUE = "REC_012";
    public static final String EMERGENCY_OVERRIDE_REQUIRED = "REC_013";

    /**
     * Constructs a new reception exception.
     *
     * @param errorCode the specific reception error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param parameters parameters for message formatting
     */
    public ReceptionException(String errorCode, String userMessage, String message, Object... parameters) {
        super(message, errorCode, userMessage, parameters);
    }

    /**
     * Constructs a new reception exception with cause.
     *
     * @param errorCode the specific reception error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    public ReceptionException(String errorCode, String userMessage, String message, Throwable cause, Object... parameters) {
        super(message, errorCode, userMessage, cause, parameters);
    }

    /**
     * Creates an exception for appointment conflict.
     *
     * @param appointmentTime the conflicting appointment time
     * @param doctorName the doctor name
     * @return the reception exception
     */
    public static ReceptionException appointmentConflict(String appointmentTime, String doctorName) {
        return new ReceptionException(
            APPOINTMENT_CONFLICT,
            String.format("Appointment conflict: Dr. %s is not available at %s", doctorName, appointmentTime),
            String.format("Appointment time conflict for doctor %s at %s", doctorName, appointmentTime),
            appointmentTime, doctorName
        );
    }

    /**
     * Creates an exception for queue full.
     *
     * @param departmentName the department name
     * @param queueSize the current queue size
     * @return the reception exception
     */
    public static ReceptionException queueFull(String departmentName, int queueSize) {
        return new ReceptionException(
            QUEUE_FULL,
            String.format("The %s department queue is currently full. Current queue size: %d", departmentName, queueSize),
            String.format("Queue full for department %s, current size: %d", departmentName, queueSize),
            departmentName, queueSize
        );
    }

    /**
     * Creates an exception for patient not found.
     *
     * @param patientId the patient ID
     * @return the reception exception
     */
    public static ReceptionException patientNotFound(Long patientId) {
        return new ReceptionException(
            PATIENT_NOT_FOUND,
            "Patient not found in the system.",
            String.format("Patient not found with ID: %d", patientId),
            patientId
        );
    }

    /**
     * Creates an exception for doctor not available.
     *
     * @param doctorName the doctor name
     * @param reason the reason for unavailability
     * @return the reception exception
     */
    public static ReceptionException doctorNotAvailable(String doctorName, String reason) {
        return new ReceptionException(
            DOCTOR_NOT_AVAILABLE,
            String.format("Dr. %s is not available: %s", doctorName, reason),
            String.format("Doctor not available: %s, reason: %s", doctorName, reason),
            doctorName, reason
        );
    }

    /**
     * Creates an exception for department closed.
     *
     * @param departmentName the department name
     * @return the reception exception
     */
    public static ReceptionException departmentClosed(String departmentName) {
        return new ReceptionException(
            DEPARTMENT_CLOSED,
            String.format("The %s department is currently closed.", departmentName),
            String.format("Department closed: %s", departmentName),
            departmentName
        );
    }

    /**
     * Creates an exception for invalid queue number.
     *
     * @param queueNumber the invalid queue number
     * @return the reception exception
     */
    public static ReceptionException invalidQueueNumber(String queueNumber) {
        return new ReceptionException(
            INVALID_QUEUE_NUMBER,
            String.format("Invalid queue number: %s", queueNumber),
            String.format("Invalid queue number format: %s", queueNumber),
            queueNumber
        );
    }

    /**
     * Creates an exception for walk-in limit exceeded.
     *
     * @param limit the limit that was exceeded
     * @return the reception exception
     */
    public static ReceptionException walkInLimitExceeded(int limit) {
        return new ReceptionException(
            WALK_IN_LIMIT_EXCEEDED,
            String.format("Walk-in patient limit exceeded. Maximum allowed: %d", limit),
            String.format("Walk-in limit exceeded: %d", limit),
            limit
        );
    }

    /**
     * Creates an exception for triage required.
     *
     * @param patientId the patient ID
     * @return the reception exception
     */
    public static ReceptionException triageRequired(Long patientId) {
        return new ReceptionException(
            TRIAGE_REQUIRED,
            "Patient must undergo triage before proceeding.",
            String.format("Triage required for patient: %d", patientId),
            patientId
        );
    }

    /**
     * Creates an exception for appointment cancelled.
     *
     * @param appointmentId the appointment ID
     * @param reason the cancellation reason
     * @return the reception exception
     */
    public static ReceptionException appointmentCancelled(Long appointmentId, String reason) {
        return new ReceptionException(
            APPOINTMENT_CANCELLED,
            String.format("Appointment has been cancelled: %s", reason),
            String.format("Appointment cancelled: %d, reason: %s", appointmentId, reason),
            appointmentId, reason
        );
    }

    /**
     * Creates an exception for duplicate registration.
     *
     * @param patientId the patient ID
     * @return the reception exception
     */
    public static ReceptionException duplicateRegistration(Long patientId) {
        return new ReceptionException(
            DUPLICATE_REGISTRATION,
            "Patient is already registered in the queue.",
            String.format("Duplicate registration for patient: %d", patientId),
            patientId
        );
    }

    /**
     * Creates an exception for schedule conflict.
     *
     * @param time the conflicting time
     * @param resource the conflicting resource
     * @return the reception exception
     */
    public static ReceptionException scheduleConflict(String time, String resource) {
        return new ReceptionException(
            SCHEDULE_CONFLICT,
            String.format("Schedule conflict at %s for %s", time, resource),
            String.format("Schedule conflict: %s, resource: %s", time, resource),
            time, resource
        );
    }

    /**
     * Creates an exception for patient already in queue.
     *
     * @param patientId the patient ID
     * @param queueNumber the existing queue number
     * @return the reception exception
     */
    public static ReceptionException patientAlreadyInQueue(Long patientId, String queueNumber) {
        return new ReceptionException(
            PATIENT_ALREADY_IN_QUEUE,
            String.format("Patient is already in queue with number: %s", queueNumber),
            String.format("Patient %d already in queue: %s", patientId, queueNumber),
            patientId, queueNumber
        );
    }

    /**
     * Creates an exception for emergency override required.
     *
     * @param operation the operation requiring override
     * @return the reception exception
     */
    public static ReceptionException emergencyOverrideRequired(String operation) {
        return new ReceptionException(
            EMERGENCY_OVERRIDE_REQUIRED,
            String.format("Emergency override required for: %s", operation),
            String.format("Emergency override required: %s", operation),
            operation
        );
    }
}
