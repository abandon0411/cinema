package com.example.quanlyrapchieuphim.config;

import com.example.quanlyrapchieuphim.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configure(http))
                
                // Cấu hình authorization
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints - Không cần authentication
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/actuator/**").permitAll()
                        
                        // Phim - Public (GET), ADMIN/STAFF (POST, PUT, DELETE)
                        .requestMatchers(HttpMethod.GET, "/api/phim/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/phim/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.PUT, "/api/phim/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.DELETE, "/api/phim/**").hasRole("ADMIN")
                        
                        // Lịch chiếu - Public (GET), ADMIN/STAFF (POST, PUT, DELETE)
                        .requestMatchers(HttpMethod.GET, "/api/lich-chieu/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/lich-chieu/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.PUT, "/api/lich-chieu/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.DELETE, "/api/lich-chieu/**").hasRole("ADMIN")
                        
                        // Suất chiếu - Public (GET), ADMIN/STAFF (POST, PUT, DELETE)
                        .requestMatchers(HttpMethod.GET, "/api/suat-chieu/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/suat-chieu/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.PUT, "/api/suat-chieu/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.DELETE, "/api/suat-chieu/**").hasRole("ADMIN")
                        
                        // Phòng chiếu - Public (GET), ADMIN only (khác)
                        .requestMatchers(HttpMethod.GET, "/api/phong-chieu/**").permitAll()
                        .requestMatchers("/api/phong-chieu/**").hasRole("ADMIN")
                        
                        // Ghế - Public (GET để xem ghế trống), ADMIN/STAFF (manage)
                        .requestMatchers(HttpMethod.GET, "/api/ghe/**").permitAll()
                        .requestMatchers("/api/ghe/**").hasAnyRole("ADMIN", "STAFF")
                        
                        // Vé - User phải đăng nhập để đặt
                        .requestMatchers(HttpMethod.GET, "/api/ve/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/ve/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/ve/**").hasAnyRole("ADMIN", "STAFF")
                        .requestMatchers(HttpMethod.DELETE, "/api/ve/**").hasAnyRole("ADMIN", "STAFF")
                        
                        // Đặt vé - User phải đăng nhập
                        .requestMatchers("/api/dat-ve/**").authenticated()
                        
                        // Khách hàng - ADMIN/STAFF only
                        .requestMatchers("/api/khach-hang/**").hasAnyRole("ADMIN", "STAFF")
                        
                        // Tất cả requests khác phải authenticate
                        .anyRequest().authenticated()
                )
                
                // Stateless session - Dùng JWT, không dùng session
                .sessionManagement(session -> 
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                
                // Add JWT filter
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
