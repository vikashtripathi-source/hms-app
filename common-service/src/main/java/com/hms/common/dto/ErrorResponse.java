package com.hms.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Error response structure")
public class ErrorResponse {
    
    @Schema(description = "Timestamp of the error", example = "2024-04-21T17:30:00")
    private LocalDateTime timestamp;
    
    @Schema(description = "HTTP status code", example = "404")
    private Integer status;
    
    @Schema(description = "Error type", example = "Resource Not Found")
    private String error;
    
    @Schema(description = "Detailed error message", example = "Patient not found with id: 123")
    private String message;
    
    @Schema(description = "Validation errors for field validation failures")
    private Map<String, String> validationErrors;
    
    @Schema(description = "Request path where the error occurred", example = "/api/patients/123")
    private String path;
}
