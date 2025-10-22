package com.example.quanlyrapchieuphim.bussinessObject.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lich_chieu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LichChieu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "phim_id", nullable = false)
    private Phim phim;

    @ManyToOne
    @JoinColumn(name = "phong_id", nullable = false)
    private PhongChieu phongChieu;

    @Column(name = "thoi_gian_bat_dau")
    private LocalDateTime thoiGianBatDau;

    @Column(name = "thoi_gian_ket_thuc")
    private LocalDateTime thoiGianKetThuc;

    @Column(name = "gia_ve")
    private Double giaVe;

    @OneToMany(mappedBy = "lichChieu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Ve> ves;
}
