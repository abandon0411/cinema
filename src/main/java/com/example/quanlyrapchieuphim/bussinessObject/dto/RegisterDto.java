package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.*;
import lombok.*;

/**
 * DTO cho đăng ký tài khoản mới
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "password")
public class RegisterDto {
    
    @NotBlank(message = "Username không được để trống")
    @Size(min = 3, max = 50, message = "Username phải từ 3-50 ký tự")
    private String username;
    
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    @Size(max = 100, message = "Email tối đa 100 ký tự")
    private String email;
    
    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 3, max = 100, message = "Mật khẩu phải từ 3-100 ký tự")
    private String password;
    
    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ tên phải từ 2-100 ký tự")
    private String hoTen;
    
    private String soDienThoai;
}

