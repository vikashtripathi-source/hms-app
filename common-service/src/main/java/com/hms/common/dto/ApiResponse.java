package com.hms.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Standard API response structure")
public class ApiResponse<T> {
    
    @Schema(description = "Timestamp of the response", example = "2024-04-21T17:30:00")
    private LocalDateTime timestamp;
    
    @Schema(description = "HTTP status code", example = "200")
    private Integer status;
    
    @Schema(description = "Response message", example = "Operation successful")
    private String message;
    
    @Schema(description = "Response data")
    private T data;
    
    @Schema(description = "Request path", example = "/api/patients")
    private String path;
    
    public static <T> ApiResponse<T> success(T data, String message, String path) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .message(message)
                .data(data)
                .path(path)
                .build();
    }
    
    public static <T> ApiResponse<T> success(T data, String path) {
        return success(data, "Operation successful", path);
    }
    
    public static <T> ApiResponse<T> created(T data, String message, String path) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(201)
                .message(message)
                .data(data)
                .path(path)
                .build();
    }
    
    public static <T> ApiResponse<T> created(T data, String path) {
        return created(data, "Resource created successfully", path);
    }
}
