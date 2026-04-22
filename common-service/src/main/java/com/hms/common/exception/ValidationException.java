package com.hms.common.exception;

/**
 * Exception thrown for validation-related errors in HMS.
 * This includes data validation, business rule validation, and constraint violations.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public class ValidationException extends HMSException {

    // Error codes for validation exceptions
    public static final String INVALID_INPUT = "VAL_001";
    public static final String REQUIRED_FIELD = "VAL_002";
    public static final String INVALID_FORMAT = "VAL_003";
    public static final String INVALID_RANGE = "VAL_004";
    public static final String DUPLICATE_VALUE = "VAL_005";
    public static final String INVALID_EMAIL = "VAL_006";
    public static final String INVALID_PHONE = "VAL_007";
    public static final String INVALID_DATE = "VAL_008";
    public static final String INVALID_STATUS_TRANSITION = "VAL_009";
    public static final String CONSTRAINT_VIOLATION = "VAL_010";
    public static final String INVALID_PASSWORD = "VAL_011";
    public static final String PASSWORD_MISMATCH = "VAL_012";

    /**
     * Constructs a new validation exception.
     *
     * @param errorCode the specific validation error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param parameters parameters for message formatting
     */
    public ValidationException(String errorCode, String userMessage, String message, Object... parameters) {
        super(message, errorCode, userMessage, parameters);
    }

    /**
     * Constructs a new validation exception with cause.
     *
     * @param errorCode the specific validation error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    public ValidationException(String errorCode, String userMessage, String message, Throwable cause, Object... parameters) {
        super(message, errorCode, userMessage, cause, parameters);
    }

    /**
     * Creates an exception for invalid input.
     *
     * @param fieldName the field name
     * @param value the invalid value
     * @param reason the reason for invalidity
     * @return the validation exception
     */
    public static ValidationException invalidInput(String fieldName, Object value, String reason) {
        return new ValidationException(
            INVALID_INPUT,
            String.format("Invalid %s: %s", fieldName, reason),
            String.format("Invalid input for field %s with value %s: %s", fieldName, value, reason),
            fieldName, value, reason
        );
    }

    /**
     * Creates an exception for required field.
     *
     * @param fieldName the field name
     * @return the validation exception
     */
    public static ValidationException requiredField(String fieldName) {
        return new ValidationException(
            REQUIRED_FIELD,
            String.format("%s is required and cannot be empty.", fieldName),
            String.format("Required field is missing: %s", fieldName),
            fieldName
        );
    }

    /**
     * Creates an exception for invalid format.
     *
     * @param fieldName the field name
     * @param expectedFormat the expected format
     * @return the validation exception
     */
    public static ValidationException invalidFormat(String fieldName, String expectedFormat) {
        return new ValidationException(
            INVALID_FORMAT,
            String.format("Invalid format for %s. Expected: %s", fieldName, expectedFormat),
            String.format("Invalid format for field %s, expected format: %s", fieldName, expectedFormat),
            fieldName, expectedFormat
        );
    }

    /**
     * Creates an exception for invalid range.
     *
     * @param fieldName the field name
     * @param value the invalid value
     * @param min the minimum allowed value
     * @param max the maximum allowed value
     * @return the validation exception
     */
    public static ValidationException invalidRange(String fieldName, Object value, Object min, Object max) {
        return new ValidationException(
            INVALID_RANGE,
            String.format("%s must be between %s and %s.", fieldName, min, max),
            String.format("Invalid range for field %s with value %s, allowed range: %s to %s", fieldName, value, min, max),
            fieldName, value, min, max
        );
    }

    /**
     * Creates an exception for duplicate value.
     *
     * @param fieldName the field name
     * @param value the duplicate value
     * @return the validation exception
     */
    public static ValidationException duplicateValue(String fieldName, Object value) {
        return new ValidationException(
            DUPLICATE_VALUE,
            String.format("A %s with this value already exists.", fieldName),
            String.format("Duplicate value for field %s: %s", fieldName, value),
            fieldName, value
        );
    }

    /**
     * Creates an exception for invalid email.
     *
     * @param email the invalid email
     * @return the validation exception
     */
    public static ValidationException invalidEmail(String email) {
        return new ValidationException(
            INVALID_EMAIL,
            "Please provide a valid email address.",
            String.format("Invalid email format: %s", email),
            email
        );
    }

    /**
     * Creates an exception for invalid phone number.
     *
     * @param phone the invalid phone number
     * @return the validation exception
     */
    public static ValidationException invalidPhone(String phone) {
        return new ValidationException(
            INVALID_PHONE,
            "Please provide a valid phone number.",
            String.format("Invalid phone number format: %s", phone),
            phone
        );
    }

    /**
     * Creates an exception for invalid date.
     *
     * @param fieldName the field name
     * @param date the invalid date
     * @param constraint the date constraint
     * @return the validation exception
     */
    public static ValidationException invalidDate(String fieldName, Object date, String constraint) {
        return new ValidationException(
            INVALID_DATE,
            String.format("Invalid %s: %s", fieldName, constraint),
            String.format("Invalid date for field %s with value %s: %s", fieldName, date, constraint),
            fieldName, date, constraint
        );
    }

    /**
     * Creates an exception for invalid status transition.
     *
     * @param currentStatus the current status
     * @param targetStatus the target status
     * @param entityType the entity type
     * @return the validation exception
     */
    public static ValidationException invalidStatusTransition(String currentStatus, String targetStatus, String entityType) {
        return new ValidationException(
            INVALID_STATUS_TRANSITION,
            String.format("Cannot transition %s from %s to %s.", entityType, currentStatus, targetStatus),
            String.format("Invalid status transition for %s: %s -> %s", entityType, currentStatus, targetStatus),
            currentStatus, targetStatus, entityType
        );
    }

    /**
     * Creates an exception for constraint violation.
     *
     * @param constraint the violated constraint
     * @param details additional details
     * @return the validation exception
     */
    public static ValidationException constraintViolation(String constraint, String details) {
        return new ValidationException(
            CONSTRAINT_VIOLATION,
            String.format("Constraint violation: %s", constraint),
            String.format("Database constraint violated: %s, details: %s", constraint, details),
            constraint, details
        );
    }

    /**
     * Creates an exception for invalid password.
     *
     * @param reason the reason for invalid password
     * @return the validation exception
     */
    public static ValidationException invalidPassword(String reason) {
        return new ValidationException(
            INVALID_PASSWORD,
            String.format("Invalid password: %s", reason),
            String.format("Password validation failed: %s", reason),
            reason
        );
    }

    /**
     * Creates an exception for password mismatch.
     *
     * @return the validation exception
     */
    public static ValidationException passwordMismatch() {
        return new ValidationException(
            PASSWORD_MISMATCH,
            "Password and confirmation password do not match.",
            "Password confirmation mismatch"
        );
    }
}
