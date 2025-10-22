package com.example.quanlyrapchieuphim.middleware.exception;

/**
 * Exception khi thời gian bắt đầu >= thời gian kết thúc
 */
public class ThoiGianKhongHopLeException extends BadRequestException {
    
    public ThoiGianKhongHopLeException() {
        super("Thời gian kết thúc phải sau thời gian bắt đầu!", 400);
    }
    
    public ThoiGianKhongHopLeException(String message) {
        super(message, 400);
    }
}


