package com.example.quanlyrapchieuphim.bussinessObject.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "dat_ve")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DatVe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ve_id", nullable = false)
    private Ve ve;

    @ManyToOne
    @JoinColumn(name = "khach_hang_id", nullable = false)
    private KhachHang khachHang;

    @Column(name = "trang_thai")
    private String trangThai; // ví dụ: "Đã thanh toán", "Chưa thanh toán"

    @Column(name = "ngay_dat")
    private String ngayDat;
}
