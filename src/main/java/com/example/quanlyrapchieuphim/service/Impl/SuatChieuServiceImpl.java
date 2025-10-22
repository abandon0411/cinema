package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.model.*;
import com.example.quanlyrapchieuphim.bussinessObject.dto.SuatChieuDto;
import com.example.quanlyrapchieuphim.mapper.SuatChieuMapper;

import com.example.quanlyrapchieuphim.repository.*;
import com.example.quanlyrapchieuphim.service.SuatChieuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SuatChieuServiceImpl implements SuatChieuService {

    private final SuatChieuRepository suatChieuRepository;
    private final PhimRepository phimRepository;
    private final PhongChieuRepository phongChieuRepository;
    private final LichChieuRepository lichChieuRepository;
    private final SuatChieuMapper mapper;

    @Override
    public SuatChieuDto create(SuatChieuDto dto) {
        Phim phim = phimRepository.findById(dto.getPhimId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phim"));
        PhongChieu phong = phongChieuRepository.findById(dto.getPhongId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng"));
        LichChieu lich = dto.getLichChieuId() != null
                ? lichChieuRepository.findById(dto.getLichChieuId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch chiếu"))
                : null;

        SuatChieu entity = mapper.toEntity(dto, phim, phong, lich);
        return mapper.toDto(suatChieuRepository.save(entity));
    }

    @Override
    public SuatChieuDto update(Long id, SuatChieuDto dto) {
        SuatChieu existing = suatChieuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy suất chiếu"));

        Phim phim = phimRepository.findById(dto.getPhimId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phim"));
        PhongChieu phong = phongChieuRepository.findById(dto.getPhongId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng"));
        LichChieu lich = dto.getLichChieuId() != null
                ? lichChieuRepository.findById(dto.getLichChieuId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch chiếu"))
                : null;

        existing.setThoiGianBatDau(dto.getThoiGianBatDau());
        existing.setThoiGianKetThuc(dto.getThoiGianKetThuc());
        existing.setPhim(phim);
        existing.setPhongChieu(phong);
        existing.setLichChieu(lich);

        return mapper.toDto(suatChieuRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        suatChieuRepository.deleteById(id);
    }

    @Override
    public SuatChieuDto getById(Long id) {
        return suatChieuRepository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy suất chiếu"));
    }

    @Override
    public List<SuatChieuDto> getAll() {
        return suatChieuRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}
