package com.example.quanlyrapchieuphim.repository;

import com.example.quanlyrapchieuphim.bussinessObject.model.KhachHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KhachHangRepository extends JpaRepository<KhachHang, Long> {
    
    // Tìm khách hàng theo email
    Optional<KhachHang> findByEmail(String email);
    
    // Tìm khách hàng theo số điện thoại
    Optional<KhachHang> findBySoDienThoai(String soDienThoai);
    
    // Tìm khách hàng theo tên (contains)
    List<KhachHang> findByHoTenContainingIgnoreCase(String hoTen);
    
    // Kiểm tra email đã tồn tại chưa
    boolean existsByEmail(String email);
    
    // Kiểm tra SĐT đã tồn tại chưa
    boolean existsBySoDienThoai(String soDienThoai);
}
