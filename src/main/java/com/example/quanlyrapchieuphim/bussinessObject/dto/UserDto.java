package com.example.quanlyrapchieuphim.bussinessObject.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO cho thông tin User (không bao gồm password)
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    
    private Long id;
    private String username;
    private String email;
    private String hoTen;
    private String soDienThoai;
    private String role;
    private Boolean enabled;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}


