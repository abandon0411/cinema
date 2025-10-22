package com.example.quanlyrapchieuphim.bussinessObject.dto;

import java.time.LocalDateTime;

/**
 * ErrorResponseDto:
 * Cấu trúc chuẩn để trả về thông tin lỗi cho client.
 */
public class ErrorResponseDto {

    private String message;           // Nội dung lỗi
    private int statusCode;           // Mã HTTP
    private LocalDateTime timestamp;  // Thời điểm xảy ra lỗi
    private String error;             // Mô tả ngắn gọn lỗi

    public ErrorResponseDto(String message, int statusCode, LocalDateTime timestamp, String error) {
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getError() {
        return error;
    }
}
