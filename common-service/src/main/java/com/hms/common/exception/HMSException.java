package com.hms.common.exception;

/**
 * Base exception class for all HMS-specific exceptions.
 * Provides common functionality for error handling, logging, and error codes.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public abstract class HMSException extends RuntimeException {

    private final String errorCode;
    private final String userMessage;
    private final Object[] parameters;

    /**
     * Constructs a new HMS exception with the specified details.
     *
     * @param message the detailed error message for logging
     * @param errorCode the HMS-specific error code
     * @param userMessage the user-friendly error message
     * @param parameters parameters for message formatting
     */
    protected HMSException(String message, String errorCode, String userMessage, Object... parameters) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
        this.parameters = parameters;
    }

    /**
     * Constructs a new HMS exception with the specified details and cause.
     *
     * @param message the detailed error message for logging
     * @param errorCode the HMS-specific error code
     * @param userMessage the user-friendly error message
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    protected HMSException(String message, String errorCode, String userMessage, Throwable cause, Object... parameters) {
        super(message, cause);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
        this.parameters = parameters;
    }

    /**
     * Gets the HMS-specific error code.
     *
     * @return the error code
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Gets the user-friendly error message.
     *
     * @return the user message
     */
    public String getUserMessage() {
        return userMessage;
    }

    /**
     * Gets the parameters used for message formatting.
     *
     * @return the parameters
     */
    public Object[] getParameters() {
        return parameters;
    }

    /**
     * Formats the user message with the provided parameters.
     *
     * @return the formatted user message
     */
    public String getFormattedMessage() {
        if (parameters != null && parameters.length > 0) {
            return String.format(userMessage, parameters);
        }
        return userMessage;
    }
}
