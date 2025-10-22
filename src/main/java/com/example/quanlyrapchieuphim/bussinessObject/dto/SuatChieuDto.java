package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class SuatChieuDto {
    private Long id;
    
    @NotNull(message = "Thời gian bắt đầu không được để trống")
    private LocalDateTime thoiGianBatDau;
    
    @NotNull(message = "Thời gian kết thúc không được để trống")
    private LocalDateTime thoiGianKetThuc;

    // <- những field mapper dùng phải tồn tại ở đây
    @NotNull(message = "Phim không được để trống")
    private Long phimId;
    
    private String tenPhim;
    
    @NotNull(message = "Phòng chiếu không được để trống")
    private Long phongId;
    
    private String tenPhong;
    
    private Long lichChieuId;
}
