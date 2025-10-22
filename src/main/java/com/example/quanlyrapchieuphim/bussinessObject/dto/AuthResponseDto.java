package com.example.quanlyrapchieuphim.bussinessObject.dto;

import lombok.*;

/**
 * DTO response sau khi đăng nhập/đăng ký thành công
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDto {
    
    private String accessToken;
    
    @Builder.Default
    private String tokenType = "Bearer";
    private Long userId;
    private String username;
    private String email;
    private String role;
    
    public AuthResponseDto(String accessToken, Long userId, String username, String email, String role) {
        this.accessToken = accessToken;
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.role = role;
    }
}

