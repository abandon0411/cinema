package com.example.quanlyrapchieuphim.repository;

import com.example.quanlyrapchieuphim.bussinessObject.model.Phim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhimRepository extends JpaRepository<Phim, Long> {
    
    // Tìm phim theo trạng thái
    List<Phim> findByTrangThai(String trangThai);
    
    // Tìm phim theo thể loại (contains)
    List<Phim> findByTheLoaiContaining(String theLoai);
    
    // Tìm phim theo tên (contains, ignore case)
    List<Phim> findByTenPhimContainingIgnoreCase(String tenPhim);
    
    // Tìm phim theo đạo diễn
    List<Phim> findByDaoDienContaining(String daoDien);
    
    // Tìm phim đang chiếu và sắp chiếu
    @Query("SELECT p FROM Phim p WHERE p.trangThai IN ('Đang chiếu', 'Sắp chiếu') ORDER BY p.ngayKhoiChieu DESC")
    List<Phim> findPhimHienTai();
    
    // Tìm phim theo thể loại và trạng thái
    @Query("SELECT p FROM Phim p WHERE p.theLoai LIKE %:theLoai% AND p.trangThai = :trangThai")
    List<Phim> findByTheLoaiAndTrangThai(@Param("theLoai") String theLoai, 
                                         @Param("trangThai") String trangThai);
}
