package com.hms.common.exception;

/**
 * Exception thrown for service-related errors in HMS.
 * This includes business logic errors, external service failures, and operational issues.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public class ServiceException extends HMSException {

    // Error codes for service exceptions
    public static final String SERVICE_UNAVAILABLE = "SVC_001";
    public static final String EXTERNAL_SERVICE_ERROR = "SVC_002";
    public static final String DATABASE_ERROR = "SVC_003";
    public static final String NETWORK_ERROR = "SVC_004";
    public static final String TIMEOUT_ERROR = "SVC_005";
    public static final String CONFIGURATION_ERROR = "SVC_006";
    public static final String RESOURCE_LIMIT_EXCEEDED = "SVC_007";
    public static final String CONCURRENT_MODIFICATION = "SVC_008";
    public static final String OPERATION_FAILED = "SVC_009";
    public static final String DEPENDENCY_ERROR = "SVC_010";

    /**
     * Constructs a new service exception.
     *
     * @param errorCode the specific service error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param parameters parameters for message formatting
     */
    public ServiceException(String errorCode, String userMessage, String message, Object... parameters) {
        super(message, errorCode, userMessage, parameters);
    }

    /**
     * Constructs a new service exception with cause.
     *
     * @param errorCode the specific service error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    public ServiceException(String errorCode, String userMessage, String message, Throwable cause, Object... parameters) {
        super(message, errorCode, userMessage, cause, parameters);
    }

    /**
     * Creates an exception for service unavailable.
     *
     * @param serviceName the name of the unavailable service
     * @return the service exception
     */
    public static ServiceException serviceUnavailable(String serviceName) {
        return new ServiceException(
            SERVICE_UNAVAILABLE,
            String.format("%s service is currently unavailable. Please try again later.", serviceName),
            String.format("Service unavailable: %s", serviceName),
            serviceName
        );
    }

    /**
     * Creates an exception for external service error.
     *
     * @param serviceName the external service name
     * @param error the error details
     * @return the service exception
     */
    public static ServiceException externalServiceError(String serviceName, String error) {
        return new ServiceException(
            EXTERNAL_SERVICE_ERROR,
            "An error occurred while communicating with an external service.",
            String.format("External service error for %s: %s", serviceName, error),
            serviceName, error
        );
    }

    /**
     * Creates an exception for database error.
     *
     * @param operation the database operation
     * @param error the error details
     * @return the service exception
     */
    public static ServiceException databaseError(String operation, String error) {
        return new ServiceException(
            DATABASE_ERROR,
            "A database error occurred. Please try again later.",
            String.format("Database error during %s: %s", operation, error),
            operation, error
        );
    }

    /**
     * Creates an exception for network error.
     *
     * @param operation the network operation
     * @param error the error details
     * @return the service exception
     */
    public static ServiceException networkError(String operation, String error) {
        return new ServiceException(
            NETWORK_ERROR,
            "A network error occurred. Please check your connection and try again.",
            String.format("Network error during %s: %s", operation, error),
            operation, error
        );
    }

    /**
     * Creates an exception for timeout error.
     *
     * @param operation the timed out operation
     * @param timeoutMs the timeout in milliseconds
     * @return the service exception
     */
    public static ServiceException timeoutError(String operation, long timeoutMs) {
        return new ServiceException(
            TIMEOUT_ERROR,
            "The operation timed out. Please try again.",
            String.format("Operation %s timed out after %d ms", operation, timeoutMs),
            operation, timeoutMs
        );
    }

    /**
     * Creates an exception for configuration error.
     *
     * @param configKey the configuration key
     * @param error the error details
     * @return the service exception
     */
    public static ServiceException configurationError(String configKey, String error) {
        return new ServiceException(
            CONFIGURATION_ERROR,
            "A configuration error occurred. Please contact administrator.",
            String.format("Configuration error for %s: %s", configKey, error),
            configKey, error
        );
    }

    /**
     * Creates an exception for resource limit exceeded.
     *
     * @param resource the resource type
     * @param limit the limit that was exceeded
     * @return the service exception
     */
    public static ServiceException resourceLimitExceeded(String resource, String limit) {
        return new ServiceException(
            RESOURCE_LIMIT_EXCEEDED,
            String.format("Resource limit exceeded for %s. Limit: %s", resource, limit),
            String.format("Resource limit exceeded: %s, limit: %s", resource, limit),
            resource, limit
        );
    }

    /**
     * Creates an exception for concurrent modification.
     *
     * @param resource the resource being modified
     * @return the service exception
     */
    public static ServiceException concurrentModification(String resource) {
        return new ServiceException(
            CONCURRENT_MODIFICATION,
            "This resource was modified by another user. Please refresh and try again.",
            String.format("Concurrent modification detected for: %s", resource),
            resource
        );
    }

    /**
     * Creates an exception for operation failure.
     *
     * @param operation the failed operation
     * @param reason the failure reason
     * @return the service exception
     */
    public static ServiceException operationFailed(String operation, String reason) {
        return new ServiceException(
            OPERATION_FAILED,
            String.format("The %s operation failed: %s", operation, reason),
            String.format("Operation failed: %s, reason: %s", operation, reason),
            operation, reason
        );
    }

    /**
     * Creates an exception for dependency error.
     *
     * @param dependency the dependency name
     * @param error the error details
     * @return the service exception
     */
    public static ServiceException dependencyError(String dependency, String error) {
        return new ServiceException(
            DEPENDENCY_ERROR,
            "A dependency error occurred. Please contact administrator.",
            String.format("Dependency error for %s: %s", dependency, error),
            dependency, error
        );
    }
}
