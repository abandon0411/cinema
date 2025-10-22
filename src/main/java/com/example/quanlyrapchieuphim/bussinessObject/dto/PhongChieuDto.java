package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PhongChieuDto {
    private Long id;
    
    @NotBlank(message = "Tên phòng chiếu không được để trống")
    @Size(min = 1, max = 50, message = "Tên phòng phải từ 1-50 ký tự")
    private String tenPhong;
    
    @NotNull(message = "Số lượng ghế không được để trống")
    @Min(value = 1, message = "Số lượng ghế phải lớn hơn 0")
    @Max(value = 500, message = "Số lượng ghế không hợp lý (tối đa 500)")
    private Integer soLuongGhe;
}
