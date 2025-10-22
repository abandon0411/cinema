package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class VeDto {
    private Long id;
    
    @NotNull(message = "Lịch chiếu không được để trống")
    private Long lichChieuId;
    
    @NotNull(message = "Ghế không được để trống")
    private Long gheId;
    
    private Long khachHangId; // Có thể null nếu chưa được đặt
    
    @NotNull(message = "Giá vé không được để trống")
    @Min(value = 1000, message = "Giá vé tối thiểu 1,000 VNĐ")
    @Max(value = 1000000, message = "Giá vé tối đa 1,000,000 VNĐ")
    private Double giaVe;
}
