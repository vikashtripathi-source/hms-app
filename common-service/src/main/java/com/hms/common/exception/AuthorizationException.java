package com.hms.common.exception;

/**
 * Exception thrown for authorization-related errors in HMS.
 * This includes permission checks, role validations, and access control errors.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public class AuthorizationException extends HMSException {

    // Error codes for authorization exceptions
    public static final String INSUFFICIENT_PERMISSIONS = "AUTHZ_001";
    public static final String ROLE_NOT_FOUND = "AUTHZ_002";
    public static final String PERMISSION_NOT_FOUND = "AUTHZ_003";
    public static final String ACCESS_GROUP_NOT_FOUND = "AUTHZ_004";
    public static final String INVALID_ROLE_ASSIGNMENT = "AUTHZ_005";
    public static final String ROLE_ALREADY_EXISTS = "AUTHZ_006";
    public static final String PERMISSION_ALREADY_EXISTS = "AUTHZ_007";
    public static final String ACCESS_DENIED = "AUTHZ_008";
    public static final String SELF_OPERATION_NOT_ALLOWED = "AUTHZ_009";

    /**
     * Constructs a new authorization exception.
     *
     * @param errorCode the specific authorization error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param parameters parameters for message formatting
     */
    public AuthorizationException(String errorCode, String userMessage, String message, Object... parameters) {
        super(message, errorCode, userMessage, parameters);
    }

    /**
     * Constructs a new authorization exception with cause.
     *
     * @param errorCode the specific authorization error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    public AuthorizationException(String errorCode, String userMessage, String message, Throwable cause, Object... parameters) {
        super(message, errorCode, userMessage, cause, parameters);
    }

    /**
     * Creates an exception for insufficient permissions.
     *
     * @param permission the required permission
     * @param userId the user ID
     * @return the authorization exception
     */
    public static AuthorizationException insufficientPermissions(String permission, Long userId) {
        return new AuthorizationException(
            INSUFFICIENT_PERMISSIONS,
            "You don't have sufficient permissions to perform this action.",
            String.format("User %s lacks permission: %s", userId, permission),
            permission, userId
        );
    }

    /**
     * Creates an exception for role not found.
     *
     * @param roleName the role name
     * @return the authorization exception
     */
    public static AuthorizationException roleNotFound(String roleName) {
        return new AuthorizationException(
            ROLE_NOT_FOUND,
            "The specified role was not found.",
            String.format("Role not found: %s", roleName),
            roleName
        );
    }

    /**
     * Creates an exception for permission not found.
     *
     * @param permissionCode the permission code
     * @return the authorization exception
     */
    public static AuthorizationException permissionNotFound(String permissionCode) {
        return new AuthorizationException(
            PERMISSION_NOT_FOUND,
            "The specified permission was not found.",
            String.format("Permission not found: %s", permissionCode),
            permissionCode
        );
    }

    /**
     * Creates an exception for access group not found.
     *
     * @param groupName the access group name
     * @return the authorization exception
     */
    public static AuthorizationException accessGroupNotFound(String groupName) {
        return new AuthorizationException(
            ACCESS_GROUP_NOT_FOUND,
            "The specified access group was not found.",
            String.format("Access group not found: %s", groupName),
            groupName
        );
    }

    /**
     * Creates an exception for invalid role assignment.
     *
     * @param roleName the role name
     * @param reason the reason for invalid assignment
     * @return the authorization exception
     */
    public static AuthorizationException invalidRoleAssignment(String roleName, String reason) {
        return new AuthorizationException(
            INVALID_ROLE_ASSIGNMENT,
            String.format("Cannot assign role '%s': %s", roleName, reason),
            String.format("Invalid role assignment for role: %s, reason: %s", roleName, reason),
            roleName, reason
        );
    }

    /**
     * Creates an exception for role already exists.
     *
     * @param roleName the role name
     * @return the authorization exception
     */
    public static AuthorizationException roleAlreadyExists(String roleName) {
        return new AuthorizationException(
            ROLE_ALREADY_EXISTS,
            "A role with this name already exists.",
            String.format("Role already exists: %s", roleName),
            roleName
        );
    }

    /**
     * Creates an exception for permission already exists.
     *
     * @param permissionCode the permission code
     * @return the authorization exception
     */
    public static AuthorizationException permissionAlreadyExists(String permissionCode) {
        return new AuthorizationException(
            PERMISSION_ALREADY_EXISTS,
            "A permission with this code already exists.",
            String.format("Permission already exists: %s", permissionCode),
            permissionCode
        );
    }

    /**
     * Creates an exception for general access denied.
     *
     * @param resource the resource being accessed
     * @param action the action being attempted
     * @return the authorization exception
     */
    public static AuthorizationException accessDenied(String resource, String action) {
        return new AuthorizationException(
            ACCESS_DENIED,
            "Access denied. You don't have permission to perform this action.",
            String.format("Access denied for %s on resource: %s", action, resource),
            resource, action
        );
    }

    /**
     * Creates an exception for self operation not allowed.
     *
     * @param operation the operation being attempted
     * @return the authorization exception
     */
    public static AuthorizationException selfOperationNotAllowed(String operation) {
        return new AuthorizationException(
            SELF_OPERATION_NOT_ALLOWED,
            String.format("You cannot perform '%s' operation on your own account.", operation),
            String.format("Self operation not allowed: %s", operation),
            operation
        );
    }
}
