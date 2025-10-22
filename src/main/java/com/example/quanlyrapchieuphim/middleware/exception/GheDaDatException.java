package com.example.quanlyrapchieuphim.middleware.exception;

/**
 * Exception khi ghế đã được đặt bởi khách hàng khác
 */
public class GheDaDatException extends BadRequestException {
    
    public GheDaDatException(String soGhe) {
        super("Ghế " + soGhe + " đã được đặt. Vui lòng chọn ghế khác!", 400);
    }
    
    public GheDaDatException(String message, int statusCode) {
        super(message, statusCode);
    }
}


