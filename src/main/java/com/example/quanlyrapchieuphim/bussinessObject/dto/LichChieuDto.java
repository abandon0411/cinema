package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LichChieuDto {
    private Long id;
    
    @NotNull(message = "Phim không được để trống")
    private Long phimId;
    
    @NotNull(message = "Phòng chiếu không được để trống")
    private Long phongId;
    
    @NotNull(message = "Thời gian bắt đầu không được để trống")
    @Future(message = "Thời gian bắt đầu phải trong tương lai")
    private LocalDateTime thoiGianBatDau;
    
    @NotNull(message = "Thời gian kết thúc không được để trống")
    @Future(message = "Thời gian kết thúc phải trong tương lai")
    private LocalDateTime thoiGianKetThuc;
    
    @NotNull(message = "Giá vé không được để trống")
    @Min(value = 1000, message = "Giá vé tối thiểu 1,000 VNĐ")
    @Max(value = 1000000, message = "Giá vé tối đa 1,000,000 VNĐ")
    private Double giaVe;
}
