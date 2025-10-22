package com.example.quanlyrapchieuphim.repository;

import com.example.quanlyrapchieuphim.bussinessObject.model.DatVe;
import com.example.quanlyrapchieuphim.bussinessObject.model.KhachHang;
import com.example.quanlyrapchieuphim.bussinessObject.model.Ve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DatVeRepository extends JpaRepository<DatVe, Long> {
    
    // Tìm đơn đặt vé theo khách hàng
    List<DatVe> findByKhachHang(KhachHang khachHang);
    
    // Tìm đơn đặt vé theo vé
    List<DatVe> findByVe(Ve ve);
    
    // Tìm đơn đặt vé theo trạng thái
    List<DatVe> findByTrangThai(String trangThai);
    
    // Tìm đơn đặt vé theo khách hàng và trạng thái
    List<DatVe> findByKhachHangAndTrangThai(KhachHang khachHang, String trangThai);
    
    // Đếm số vé đã đặt của khách hàng
    @Query("SELECT COUNT(dv) FROM DatVe dv WHERE dv.khachHang.id = :khachHangId")
    long countByKhachHang(@Param("khachHangId") Long khachHangId);
    
    // Đếm vé theo trạng thái
    @Query("SELECT COUNT(dv) FROM DatVe dv WHERE dv.trangThai = :trangThai")
    long countByTrangThai(@Param("trangThai") String trangThai);
}
