package com.example.quanlyrapchieuphim.bussinessObject.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "phim")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Phim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_phim", nullable = false)
    private String tenPhim;

    @Column(name = "the_loai")
    private String theLoai;

    @Column(name = "dao_dien")
    private String daoDien;

    @Column(name = "dien_vien")
    private String dienVien;

    @Column(name = "thoi_luong")
    private Integer thoiLuong; // phút

    @Column(name = "ngay_khoi_chieu")
    private String ngayKhoiChieu;

    @Column(name = "mo_ta", columnDefinition = "TEXT")
    private String moTa;

    @Column(name = "hinh_anh")
    private String hinhAnh;

    @Column(name = "trang_thai")
    private String trangThai;

    @OneToMany(mappedBy = "phim", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LichChieu> lichChieus;
}
