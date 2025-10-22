package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PhimDto {
    private Long id;
    
    @NotBlank(message = "Tên phim không được để trống")
    @Size(min = 1, max = 200, message = "Tên phim phải từ 1-200 ký tự")
    private String tenPhim;
    
    @NotBlank(message = "Thể loại không được để trống")
    @Size(max = 100, message = "Thể loại tối đa 100 ký tự")
    private String theLoai;
    
    @Size(max = 100, message = "Tên đạo diễn tối đa 100 ký tự")
    private String daoDien;
    
    @Size(max = 200, message = "Tên diễn viên tối đa 200 ký tự")
    private String dienVien;
    
    @NotNull(message = "Thời lượng phim không được để trống")
    @Min(value = 1, message = "Thời lượng phim phải lớn hơn 0 phút")
    @Max(value = 500, message = "Thời lượng phim không hợp lý (tối đa 500 phút)")
    private Integer thoiLuong;
    
    @NotBlank(message = "Ngày khởi chiếu không được để trống")
    private String ngayKhoiChieu;
    
    @Size(max = 2000, message = "Mô tả tối đa 2000 ký tự")
    private String moTa;
    
    @Size(max = 500, message = "URL hình ảnh tối đa 500 ký tự")
    private String hinhAnh;
    
    @NotBlank(message = "Trạng thái phim không được để trống")
    @Pattern(regexp = "^(Đang chiếu|Sắp chiếu|Ngừng chiếu)$", 
             message = "Trạng thái phải là: Đang chiếu, Sắp chiếu, hoặc Ngừng chiếu")
    private String trangThai;
}
