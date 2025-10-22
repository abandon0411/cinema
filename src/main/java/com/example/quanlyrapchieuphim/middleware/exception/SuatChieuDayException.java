package com.example.quanlyrapchieuphim.middleware.exception;

/**
 * Exception khi suất chiếu đã hết ghế
 */
public class SuatChieuDayException extends BadRequestException {
    
    public SuatChieuDayException(Long suatChieuId) {
        super("Suất chiếu #" + suatChieuId + " đã hết ghế. Vui lòng chọn suất khác!", 400);
    }
    
    public SuatChieuDayException(String message) {
        super(message, 400);
    }
}


