package com.example.quanlyrapchieuphim.middleware.exception;

/**
 * Exception khi thời gian chiếu bị trùng trong cùng 1 phòng
 */
public class ThoiGianChieuTrungException extends BadRequestException {
    
    public ThoiGianChieuTrungException(String tenPhong) {
        super("Phòng " + tenPhong + " đã có lịch chiếu trùng thời gian!", 400);
    }
    
    public ThoiGianChieuTrungException(String message, int statusCode) {
        super(message, statusCode);
    }
}


