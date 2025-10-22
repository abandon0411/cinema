package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DatVeDto {
    private Long id;
    
    @NotNull(message = "Vé không được để trống")
    private Long veId;
    
    @NotNull(message = "Khách hàng không được để trống")
    private Long khachHangId;
    
    @NotBlank(message = "Trạng thái đặt vé không được để trống")
    @Pattern(regexp = "^(Đã thanh toán|Chưa thanh toán|Đã hủy)$", 
             message = "Trạng thái phải là: Đã thanh toán, Chưa thanh toán, hoặc Đã hủy")
    private String trangThai;
    
    @NotBlank(message = "Ngày đặt không được để trống")
    private String ngayDat;
}
