package com.example.quanlyrapchieuphim.repository;

import com.example.quanlyrapchieuphim.bussinessObject.model.LichChieu;
import com.example.quanlyrapchieuphim.bussinessObject.model.Phim;
import com.example.quanlyrapchieuphim.bussinessObject.model.PhongChieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LichChieuRepository extends JpaRepository<LichChieu, Long> {
    
    // Tìm lịch chiếu theo phim
    List<LichChieu> findByPhim(Phim phim);
    
    // Tìm lịch chiếu theo phòng
    List<LichChieu> findByPhongChieu(PhongChieu phongChieu);
    
    // Tìm lịch chiếu theo phim và phòng
    List<LichChieu> findByPhimAndPhongChieu(Phim phim, PhongChieu phongChieu);
    
    // Tìm lịch chiếu trong khoảng thời gian
    @Query("SELECT lc FROM LichChieu lc WHERE lc.thoiGianBatDau >= :tuNgay AND lc.thoiGianKetThuc <= :denNgay")
    List<LichChieu> findByThoiGianBetween(@Param("tuNgay") LocalDateTime tuNgay, 
                                          @Param("denNgay") LocalDateTime denNgay);
    
    // Tìm lịch chiếu theo phim trong khoảng thời gian
    @Query("SELECT lc FROM LichChieu lc WHERE lc.phim.id = :phimId " +
           "AND lc.thoiGianBatDau >= :tuNgay AND lc.thoiGianKetThuc <= :denNgay " +
           "ORDER BY lc.thoiGianBatDau ASC")
    List<LichChieu> findByPhimAndThoiGian(@Param("phimId") Long phimId, 
                                          @Param("tuNgay") LocalDateTime tuNgay,
                                          @Param("denNgay") LocalDateTime denNgay);
    
    // Kiểm tra thời gian chiếu có bị trùng không (trong cùng phòng)
    @Query("SELECT CASE WHEN COUNT(lc) > 0 THEN true ELSE false END FROM LichChieu lc " +
           "WHERE lc.phongChieu.id = :phongId " +
           "AND ((lc.thoiGianBatDau < :thoiGianKetThuc AND lc.thoiGianKetThuc > :thoiGianBatDau))")
    boolean existsThoiGianTrung(@Param("phongId") Long phongId,
                                @Param("thoiGianBatDau") LocalDateTime thoiGianBatDau,
                                @Param("thoiGianKetThuc") LocalDateTime thoiGianKetThuc);
    
    // Kiểm tra thời gian chiếu có bị trùng không (update - bỏ qua ID hiện tại)
    @Query("SELECT CASE WHEN COUNT(lc) > 0 THEN true ELSE false END FROM LichChieu lc " +
           "WHERE lc.phongChieu.id = :phongId AND lc.id <> :lichChieuId " +
           "AND ((lc.thoiGianBatDau < :thoiGianKetThuc AND lc.thoiGianKetThuc > :thoiGianBatDau))")
    boolean existsThoiGianTrungExcludeId(@Param("phongId") Long phongId,
                                         @Param("lichChieuId") Long lichChieuId,
                                         @Param("thoiGianBatDau") LocalDateTime thoiGianBatDau,
                                         @Param("thoiGianKetThuc") LocalDateTime thoiGianKetThuc);
}
