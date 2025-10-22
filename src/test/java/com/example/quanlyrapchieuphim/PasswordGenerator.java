package com.example.quanlyrapchieuphim;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utility để generate BCrypt password hash
 * Chạy class này để tạo password hash cho data.sql
 */
public class PasswordGenerator {
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String password = "admin123";
        String hash = encoder.encode(password);
        
        System.out.println("Password: " + password);
        System.out.println("BCrypt Hash: " + hash);
        System.out.println();
        
        // Generate cho nhiều password
        String[] passwords = {"admin123", "123456", "password"};
        for (String pwd : passwords) {
            System.out.println("Password: " + pwd);
            System.out.println("Hash: " + encoder.encode(pwd));
            System.out.println();
        }
    }
}


