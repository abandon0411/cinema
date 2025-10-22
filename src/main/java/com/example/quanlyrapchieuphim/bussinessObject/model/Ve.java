package com.example.quanlyrapchieuphim.bussinessObject.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ve")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ve {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "lich_chieu_id", nullable = false)
    private LichChieu lichChieu;

    @ManyToOne
    @JoinColumn(name = "ghe_id", nullable = false)
    private Ghe ghe;

    @ManyToOne
    @JoinColumn(name = "khach_hang_id")
    private KhachHang khachHang;

    @Column(name = "gia_ve")
    private Double giaVe;

    @Column(name = "trang_thai")
    private String trangThai; // "Đã đặt" / "Chưa đặt"
}
