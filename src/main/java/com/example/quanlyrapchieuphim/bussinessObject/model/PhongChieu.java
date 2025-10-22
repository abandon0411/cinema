package com.example.quanlyrapchieuphim.bussinessObject.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "phong_chieu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PhongChieu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_phong")
    private String tenPhong;

    @Column(name = "so_luong_ghe")
    private Integer soLuongGhe;

    @OneToMany(mappedBy = "phongChieu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Ghe> ghes;

    @OneToMany(mappedBy = "phongChieu", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LichChieu> lichChieus;
}
