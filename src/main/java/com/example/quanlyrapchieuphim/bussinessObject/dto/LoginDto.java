package com.example.quanlyrapchieuphim.bussinessObject.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * DTO cho đăng nhập
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "password")
public class LoginDto {
    
    @NotBlank(message = "Username hoặc email không được để trống")
    private String usernameOrEmail;
    
    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;
}


