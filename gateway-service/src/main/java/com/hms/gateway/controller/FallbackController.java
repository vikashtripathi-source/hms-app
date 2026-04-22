package com.hms.gateway.controller;

import com.hms.gateway.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
@Slf4j
@Tag(name = "Fallback Controller", description = "Fallback endpoints for service failures")
public class FallbackController {

    @GetMapping("/patient")
    @Operation(summary = "Patient service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when patient service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> patientServiceFallback() {
        log.warn("Patient service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "Patient service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("Patient Service Unavailable")
                .data(fallbackData)
                .path("/fallback/patient")
                .build();
    }

    @GetMapping("/staff")
    @Operation(summary = "Staff service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when staff service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> staffServiceFallback() {
        log.warn("Staff service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "Staff service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("Staff Service Unavailable")
                .data(fallbackData)
                .path("/fallback/staff")
                .build();
    }

    @GetMapping("/opd")
    @Operation(summary = "OPD service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when OPD service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> opdServiceFallback() {
        log.warn("OPD service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "OPD service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("OPD Service Unavailable")
                .data(fallbackData)
                .path("/fallback/opd")
                .build();
    }

    @GetMapping("/ipd")
    @Operation(summary = "IPD service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when IPD service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> ipdServiceFallback() {
        log.warn("IPD service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "IPD service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("IPD Service Unavailable")
                .data(fallbackData)
                .path("/fallback/ipd")
                .build();
    }

    @GetMapping("/billing")
    @Operation(summary = "Billing service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when billing service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> billingServiceFallback() {
        log.warn("Billing service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "Billing service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("Billing Service Unavailable")
                .data(fallbackData)
                .path("/fallback/billing")
                .build();
    }

    @GetMapping("/reception")
    @Operation(summary = "Reception service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when reception service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> receptionServiceFallback() {
        log.warn("Reception service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "Reception service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("Reception Service Unavailable")
                .data(fallbackData)
                .path("/fallback/reception")
                .build();
    }

    @GetMapping("/notification")
    @Operation(summary = "Notification service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when notification service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> notificationServiceFallback() {
        log.warn("Notification service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "Notification service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("Notification Service Unavailable")
                .data(fallbackData)
                .path("/fallback/notification")
                .build();
    }

    @GetMapping("/it")
    @Operation(summary = "IT service fallback")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Fallback response when IT service is unavailable",
        content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    public ApiResponse<Map<String, String>> itServiceFallback() {
        log.warn("IT service is unavailable. Returning fallback response.");
        
        Map<String, String> fallbackData = new HashMap<>();
        fallbackData.put("message", "IT service is temporarily unavailable");
        fallbackData.put("retryAfter", "30 seconds");
        fallbackData.put("contact", "support@hms.com");
        
        return ApiResponse.<Map<String, String>>builder()
                .timestamp(LocalDateTime.now())
                .status(503)
                .message("IT Service Unavailable")
                .data(fallbackData)
                .path("/fallback/it")
                .build();
    }
}
