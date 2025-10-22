package com.example.quanlyrapchieuphim.repository;

import com.example.quanlyrapchieuphim.bussinessObject.model.Ghe;
import com.example.quanlyrapchieuphim.bussinessObject.model.PhongChieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GheRepository extends JpaRepository<Ghe, Long> {
    
    // Tìm tất cả ghế trong phòng
    List<Ghe> findByPhongChieu(PhongChieu phongChieu);
    
    // Tìm ghế theo phòng và số ghế
    Optional<Ghe> findByPhongChieuAndSoGhe(PhongChieu phongChieu, String soGhe);
    
    // Tìm ghế theo phòng và loại ghế
    List<Ghe> findByPhongChieuAndLoaiGhe(PhongChieu phongChieu, String loaiGhe);
    
    // Tìm ghế theo trạng thái (true = còn trống, false = đang sửa chữa)
    List<Ghe> findByPhongChieuAndTrangThai(PhongChieu phongChieu, Boolean trangThai);
    
    // Kiểm tra ghế đã tồn tại chưa (để tránh duplicate)
    @Query("SELECT CASE WHEN COUNT(g) > 0 THEN true ELSE false END FROM Ghe g " +
           "WHERE g.phongChieu.id = :phongId AND g.soGhe = :soGhe")
    boolean existsByPhongAndSoGhe(@Param("phongId") Long phongId, 
                                   @Param("soGhe") String soGhe);
    
    // Đếm số ghế trong phòng theo loại
    @Query("SELECT COUNT(g) FROM Ghe g WHERE g.phongChieu.id = :phongId AND g.loaiGhe = :loaiGhe")
    long countByPhongAndLoai(@Param("phongId") Long phongId, 
                             @Param("loaiGhe") String loaiGhe);
}
