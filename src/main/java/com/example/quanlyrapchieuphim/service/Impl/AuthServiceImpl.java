package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.AuthResponseDto;
import com.example.quanlyrapchieuphim.bussinessObject.dto.LoginDto;
import com.example.quanlyrapchieuphim.bussinessObject.dto.RegisterDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.Role;
import com.example.quanlyrapchieuphim.bussinessObject.model.User;
import com.example.quanlyrapchieuphim.middleware.exception.BadRequestException;
import com.example.quanlyrapchieuphim.middleware.exception.DuplicateException;
import com.example.quanlyrapchieuphim.repository.UserRepository;
import com.example.quanlyrapchieuphim.service.AuthService;
import com.example.quanlyrapchieuphim.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    
    @Override
    @Transactional
    public AuthResponseDto register(RegisterDto registerDto) {
        // 1. Kiểm tra username đã tồn tại chưa
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            throw new DuplicateException("Username '" + registerDto.getUsername() + "' đã tồn tại!");
        }
        
        // 2. Kiểm tra email đã tồn tại chưa
        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new DuplicateException("Email '" + registerDto.getEmail() + "' đã được sử dụng!");
        }
        
        // 3. Tạo user mới
        User user = User.builder()
                .username(registerDto.getUsername())
                .email(registerDto.getEmail())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .hoTen(registerDto.getHoTen())
                .soDienThoai(registerDto.getSoDienThoai())
                .role(Role.USER) // Mặc định là USER
                .enabled(true)
                .build();
        
        User savedUser = userRepository.save(user);
        
        // 4. Generate JWT token
        String token = jwtUtil.generateTokenFromUsername(savedUser.getUsername());
        
        // 5. Return response
        return new AuthResponseDto(
                token,
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );
    }
    
    @Override
    public AuthResponseDto login(LoginDto loginDto) {
        try {
            // 1. Authenticate user
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDto.getUsernameOrEmail(),
                            loginDto.getPassword()
                    )
            );
            
            // 2. Set authentication vào SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // 3. Generate JWT token
            String token = jwtUtil.generateToken(authentication);
            
            // 4. Lấy user info
            User user = userRepository.findByUsernameOrEmail(
                    loginDto.getUsernameOrEmail(),
                    loginDto.getUsernameOrEmail()
            ).orElseThrow(() -> new BadRequestException("User không tồn tại!", 404));
            
            // 5. Return response
            return new AuthResponseDto(
                    token,
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole().name()
            );
            
        } catch (BadCredentialsException e) {
            throw new BadRequestException("Username hoặc mật khẩu không đúng!", 401);
        }
    }
}


