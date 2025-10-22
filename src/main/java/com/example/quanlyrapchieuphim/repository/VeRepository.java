package com.example.quanlyrapchieuphim.repository;

import com.example.quanlyrapchieuphim.bussinessObject.model.Ve;
import com.example.quanlyrapchieuphim.bussinessObject.model.LichChieu;
import com.example.quanlyrapchieuphim.bussinessObject.model.Ghe;
import com.example.quanlyrapchieuphim.bussinessObject.model.KhachHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VeRepository extends JpaRepository<Ve, Long> {
    
    // Tìm tất cả vé của một lịch chiếu
    List<Ve> findByLichChieu(LichChieu lichChieu);
    
    // Tìm tất cả vé của một ghế
    List<Ve> findByGhe(Ghe ghe);
    
    // Tìm vé theo lịch chiếu và ghế (để check ghế đã đặt chưa)
    Optional<Ve> findByLichChieuAndGhe(LichChieu lichChieu, Ghe ghe);
    
    // Tìm tất cả vé của khách hàng
    List<Ve> findByKhachHang(KhachHang khachHang);
    
    // Tìm vé theo lịch chiếu và trạng thái
    List<Ve> findByLichChieuAndTrangThai(LichChieu lichChieu, String trangThai);
    
    // Đếm số ghế đã đặt trong lịch chiếu
    @Query("SELECT COUNT(v) FROM Ve v WHERE v.lichChieu.id = :lichChieuId AND v.trangThai = 'Đã đặt'")
    long countGheDaDatByLichChieu(@Param("lichChieuId") Long lichChieuId);
    
    // Kiểm tra ghế đã được đặt chưa cho lịch chiếu cụ thể
    @Query("SELECT CASE WHEN COUNT(v) > 0 THEN true ELSE false END FROM Ve v " +
           "WHERE v.lichChieu.id = :lichChieuId AND v.ghe.id = :gheId AND v.trangThai = 'Đã đặt'")
    boolean existsByLichChieuAndGheAndDaDat(@Param("lichChieuId") Long lichChieuId, 
                                             @Param("gheId") Long gheId);
}
