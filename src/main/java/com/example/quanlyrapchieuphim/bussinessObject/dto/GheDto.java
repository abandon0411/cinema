package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class GheDto {
    private Long id;
    
    @NotBlank(message = "Số ghế không được để trống")
    @Size(min = 1, max = 10, message = "Số ghế phải từ 1-10 ký tự")
    @Pattern(regexp = "^[A-Z][0-9]{1,2}$", 
             message = "Số ghế không hợp lệ (VD: A1, B10, C5)")
    private String soGhe;
    
    @NotBlank(message = "Loại ghế không được để trống")
    @Pattern(regexp = "^(VIP|Thường)$", 
             message = "Loại ghế phải là: VIP hoặc Thường")
    private String loaiGhe;
    
    @NotNull(message = "Phòng chiếu không được để trống")
    private Long phongId;
    
    @NotNull(message = "Trạng thái ghế không được để trống")
    private Boolean trangThai;
}
