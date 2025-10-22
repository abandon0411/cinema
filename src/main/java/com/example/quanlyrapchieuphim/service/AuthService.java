package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.AuthResponseDto;
import com.example.quanlyrapchieuphim.bussinessObject.dto.LoginDto;
import com.example.quanlyrapchieuphim.bussinessObject.dto.RegisterDto;

public interface AuthService {
    
    /**
     * Đăng ký tài khoản mới
     */
    AuthResponseDto register(RegisterDto registerDto);
    
    /**
     * Đăng nhập
     */
    AuthResponseDto login(LoginDto loginDto);
}


