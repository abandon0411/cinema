package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.model.*;
import com.example.quanlyrapchieuphim.bussinessObject.dto.SuatChieuDto;
import org.springframework.stereotype.Component;

@Component
public class SuatChieuMapper {

    public SuatChieuDto toDto(SuatChieu suatChieu) {
        if (suatChieu == null) return null;

        return SuatChieuDto.builder()
                .id(suatChieu.getId())
                .thoiGianBatDau(suatChieu.getThoiGianBatDau())
                .thoiGianKetThuc(suatChieu.getThoiGianKetThuc())
                .phimId(suatChieu.getPhim() != null ? suatChieu.getPhim().getId() : null)
                .tenPhim(suatChieu.getPhim() != null ? suatChieu.getPhim().getTenPhim() : null)
                .phongId(suatChieu.getPhongChieu() != null ? suatChieu.getPhongChieu().getId() : null)
                .tenPhong(suatChieu.getPhongChieu() != null ? suatChieu.getPhongChieu().getTenPhong() : null)
                .lichChieuId(suatChieu.getLichChieu() != null ? suatChieu.getLichChieu().getId() : null)
                .build();
    }

    public SuatChieu toEntity(SuatChieuDto dto, Phim phim, PhongChieu phongChieu, LichChieu lichChieu) {
        if (dto == null) return null;

        return SuatChieu.builder()
                .id(dto.getId())
                .thoiGianBatDau(dto.getThoiGianBatDau())
                .thoiGianKetThuc(dto.getThoiGianKetThuc())
                .phim(phim)
                .phongChieu(phongChieu)
                .lichChieu(lichChieu)
                .build();
    }
}
