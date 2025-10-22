package com.example.quanlyrapchieuphim.bussinessObject.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "ghe")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ghe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "so_ghe")
    private String soGhe;

    @Column(name = "loai_ghe")
    private String loaiGhe; // VIP / Thường

    @Column(name = "trang_thai")
    private Boolean trangThai;

    @ManyToOne
    @JoinColumn(name = "phong_id", nullable = false)
    private PhongChieu phongChieu;

    @OneToMany(mappedBy = "ghe", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Ve> ves;
}
