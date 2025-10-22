package com.example.quanlyrapchieuphim.middleware;


import com.example.quanlyrapchieuphim.bussinessObject.dto.ErrorResponseDto;
import com.example.quanlyrapchieuphim.middleware.exception.*;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * GlobalExceptionHandler:
 * Xử lý tất cả các Exception trong toàn bộ ứng dụng
 * và trả về thông tin lỗi có cấu trúc thống nhất.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Xử lý NotFoundException (lỗi 404)
     */
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErrorResponseDto> handleNotFoundException(NotFoundException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                LocalDateTime.now(),
                "Resource not found"
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    /**
     * Xử lý BadRequestException và InvalidInputException (lỗi 400)
     */
    @ExceptionHandler({BadRequestException.class, InvalidInputException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponseDto> handleBadRequestException(Exception ex) {
        int statusCode = (ex instanceof BadRequestException)
                ? ((BadRequestException) ex).getStatusCode()
                : ((InvalidInputException) ex).getStatusCode();

        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                statusCode,
                LocalDateTime.now(),
                "Bad request"
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Xử lý lỗi validation khi dùng @Valid trong RequestBody
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

    /**
     * Xử lý lỗi vi phạm ràng buộc (ConstraintViolationException)
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, String>> handleConstraintViolationException(ConstraintViolationException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        ex.getConstraintViolations().forEach(cv -> {
            String field = cv.getPropertyPath().toString();
            String message = cv.getMessage();
            errorResponse.put(field, message);
        });
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /**
     * Xử lý GheDaDatException (ghế đã được đặt)
     */
    @ExceptionHandler(GheDaDatException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponseDto> handleGheDaDatException(GheDaDatException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                ex.getStatusCode(),
                LocalDateTime.now(),
                "Ghế đã được đặt"
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Xử lý SuatChieuDayException (suất chiếu hết ghế)
     */
    @ExceptionHandler(SuatChieuDayException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponseDto> handleSuatChieuDayException(SuatChieuDayException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                ex.getStatusCode(),
                LocalDateTime.now(),
                "Suất chiếu đã đầy"
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Xử lý ThoiGianChieuTrungException (thời gian chiếu trùng)
     */
    @ExceptionHandler(ThoiGianChieuTrungException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ErrorResponseDto> handleThoiGianChieuTrungException(ThoiGianChieuTrungException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                HttpStatus.CONFLICT.value(),
                LocalDateTime.now(),
                "Thời gian chiếu bị trùng"
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    /**
     * Xử lý ThoiGianKhongHopLeException (thời gian không hợp lệ)
     */
    @ExceptionHandler(ThoiGianKhongHopLeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponseDto> handleThoiGianKhongHopLeException(ThoiGianKhongHopLeException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                ex.getStatusCode(),
                LocalDateTime.now(),
                "Thời gian không hợp lệ"
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Xử lý DuplicateException (dữ liệu trùng)
     */
    @ExceptionHandler(DuplicateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ErrorResponseDto> handleDuplicateException(DuplicateException ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                HttpStatus.CONFLICT.value(),
                LocalDateTime.now(),
                "Dữ liệu trùng lặp"
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    /**
     * Xử lý tất cả các Exception còn lại (catch all)
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ErrorResponseDto> handleGlobalException(Exception ex) {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                LocalDateTime.now(),
                "Internal server error"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
