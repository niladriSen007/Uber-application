package com.uber.Uber.application.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private String status;          // "success" or "error"
    private int statusCode;         // HTTP status code e.g. 200, 201, 400, 404, 500
    private T data;                 // actual payload
    private String error;           // error message or null

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    // ── Factory helpers ───────────────────────────────────────────────────────

    public static <T> ApiResponse<T> success(T data, int statusCode) {
        return ApiResponse.<T>builder()
                .status("success")
                .statusCode(statusCode)
                .data(data)
                .error(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponse<T> success(T data) {
        return success(data, 200);
    }

    public static <T> ApiResponse<T> error(String errorMessage, int statusCode) {
        return ApiResponse.<T>builder()
                .status("error")
                .statusCode(statusCode)
                .data(null)
                .error(errorMessage)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
