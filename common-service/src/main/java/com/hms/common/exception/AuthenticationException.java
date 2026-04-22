package com.hms.common.exception;

/**
 * Exception thrown for authentication-related errors in HMS.
 * This includes login failures, token issues, and authentication validation errors.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public class AuthenticationException extends HMSException {

    // Error codes for authentication exceptions
    public static final String INVALID_CREDENTIALS = "AUTH_001";
    public static final String USER_NOT_FOUND = "AUTH_002";
    public static final String USER_INACTIVE = "AUTH_003";
    public static final String TOKEN_EXPIRED = "AUTH_004";
    public static final String TOKEN_INVALID = "AUTH_005";
    public static final String ACCESS_DENIED = "AUTH_006";
    public static final String ACCOUNT_LOCKED = "AUTH_007";
    public static final String PASSWORD_EXPIRED = "AUTH_008";
    public static final String INVALID_TOKEN_FORMAT = "AUTH_009";

    /**
     * Constructs a new authentication exception.
     *
     * @param errorCode the specific authentication error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param parameters parameters for message formatting
     */
    public AuthenticationException(String errorCode, String userMessage, String message, Object... parameters) {
        super(message, errorCode, userMessage, parameters);
    }

    /**
     * Constructs a new authentication exception with cause.
     *
     * @param errorCode the specific authentication error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    public AuthenticationException(String errorCode, String userMessage, String message, Throwable cause, Object... parameters) {
        super(message, errorCode, userMessage, cause, parameters);
    }

    /**
     * Creates an exception for invalid credentials.
     *
     * @param email the user email
     * @return the authentication exception
     */
    public static AuthenticationException invalidCredentials(String email) {
        return new AuthenticationException(
            INVALID_CREDENTIALS,
            "Invalid email or password. Please check your credentials and try again.",
            String.format("Invalid login attempt for user: %s", email),
            email
        );
    }

    /**
     * Creates an exception for user not found.
     *
     * @param email the user email
     * @return the authentication exception
     */
    public static AuthenticationException userNotFound(String email) {
        return new AuthenticationException(
            USER_NOT_FOUND,
            "User account not found. Please contact administrator.",
            String.format("User not found with email: %s", email),
            email
        );
    }

    /**
     * Creates an exception for inactive user.
     *
     * @param email the user email
     * @return the authentication exception
     */
    public static AuthenticationException userInactive(String email) {
        return new AuthenticationException(
            USER_INACTIVE,
            "Your account has been deactivated. Please contact administrator.",
            String.format("Login attempt for inactive user: %s", email),
            email
        );
    }

    /**
     * Creates an exception for expired token.
     *
     * @return the authentication exception
     */
    public static AuthenticationException tokenExpired() {
        return new AuthenticationException(
            TOKEN_EXPIRED,
            "Your session has expired. Please login again.",
            "JWT token has expired"
        );
    }

    /**
     * Creates an exception for invalid token.
     *
     * @return the authentication exception
     */
    public static AuthenticationException tokenInvalid() {
        return new AuthenticationException(
            TOKEN_INVALID,
            "Invalid authentication token. Please login again.",
            "JWT token is invalid or malformed"
        );
    }

    /**
     * Creates an exception for access denied.
     *
     * @param resource the resource being accessed
     * @return the authentication exception
     */
    public static AuthenticationException accessDenied(String resource) {
        return new AuthenticationException(
            ACCESS_DENIED,
            "You don't have permission to access this resource.",
            String.format("Access denied for resource: %s", resource),
            resource
        );
    }

    /**
     * Creates an exception for locked account.
     *
     * @param email the user email
     * @return the authentication exception
     */
    public static AuthenticationException accountLocked(String email) {
        return new AuthenticationException(
            ACCOUNT_LOCKED,
            "Your account has been locked due to multiple failed login attempts. Please contact administrator.",
            String.format("Account locked for user: %s", email),
            email
        );
    }

    /**
     * Creates an exception for expired password.
     *
     * @return the authentication exception
     */
    public static AuthenticationException passwordExpired() {
        return new AuthenticationException(
            PASSWORD_EXPIRED,
            "Your password has expired. Please change your password.",
            "User password has expired"
        );
    }
}
