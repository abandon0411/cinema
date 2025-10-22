package com.example.quanlyrapchieuphim.middleware.exception;

/**
 * Exception khi dữ liệu bị trùng (duplicate)
 */
public class DuplicateException extends BadRequestException {
    
    public DuplicateException(String resourceName, String fieldName, String value) {
        super(resourceName + " với " + fieldName + " '" + value + "' đã tồn tại!", 409);
    }
    
    public DuplicateException(String message) {
        super(message, 409);
    }
}


