package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.LichChieuDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.LichChieu;
import com.example.quanlyrapchieuphim.bussinessObject.model.Phim;
import com.example.quanlyrapchieuphim.bussinessObject.model.PhongChieu;
import com.example.quanlyrapchieuphim.middleware.exception.*;
import com.example.quanlyrapchieuphim.repository.LichChieuRepository;
import com.example.quanlyrapchieuphim.repository.PhimRepository;
import com.example.quanlyrapchieuphim.repository.PhongChieuRepository;
import com.example.quanlyrapchieuphim.service.LichChieuService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LichChieuServiceImpl implements LichChieuService {

    private final LichChieuRepository lichChieuRepository;
    private final PhimRepository phimRepository;
    private final PhongChieuRepository phongChieuRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<LichChieuDto> getAll() {
        return lichChieuRepository.findAll()
                .stream()
                .map(lichChieu -> modelMapper.map(lichChieu, LichChieuDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public LichChieuDto getById(Long id) {
        LichChieu lichChieu = lichChieuRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy lịch chiếu ID: " + id, 404));
        return modelMapper.map(lichChieu, LichChieuDto.class);
    }

    @Override
    @Transactional
    public LichChieuDto create(LichChieuDto dto) {
        // 1. Validate thời gian
        validateThoiGian(dto);
        
        // 2. Kiểm tra phim tồn tại
        Phim phim = phimRepository.findById(dto.getPhimId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phim ID: " + dto.getPhimId(), 404));
        
        // 3. Kiểm tra phòng tồn tại
        PhongChieu phongChieu = phongChieuRepository.findById(dto.getPhongId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phòng chiếu ID: " + dto.getPhongId(), 404));
        
        // 4. Kiểm tra thời gian chiếu có bị trùng không
        boolean thoiGianTrung = lichChieuRepository.existsThoiGianTrung(
                dto.getPhongId(),
                dto.getThoiGianBatDau(),
                dto.getThoiGianKetThuc()
        );
        
        if (thoiGianTrung) {
            throw new ThoiGianChieuTrungException(phongChieu.getTenPhong());
        }
        
        // 5. Tạo lịch chiếu
        LichChieu entity = new LichChieu();
        entity.setPhim(phim);
        entity.setPhongChieu(phongChieu);
        entity.setThoiGianBatDau(dto.getThoiGianBatDau());
        entity.setThoiGianKetThuc(dto.getThoiGianKetThuc());
        entity.setGiaVe(dto.getGiaVe());
        
        LichChieu saved = lichChieuRepository.save(entity);
        return modelMapper.map(saved, LichChieuDto.class);
    }

    @Override
    @Transactional
    public LichChieuDto update(Long id, LichChieuDto dto) {
        // 1. Validate thời gian
        validateThoiGian(dto);
        
        // 2. Kiểm tra lịch chiếu tồn tại
        LichChieu existing = lichChieuRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy lịch chiếu ID: " + id, 404));
        
        // 3. Nếu update phim
        if (dto.getPhimId() != null && !dto.getPhimId().equals(existing.getPhim().getId())) {
            Phim phim = phimRepository.findById(dto.getPhimId())
                    .orElseThrow(() -> new NotFoundException("Không tìm thấy phim ID: " + dto.getPhimId(), 404));
            existing.setPhim(phim);
        }
        
        // 4. Nếu update phòng hoặc thời gian -> check trùng
        if (dto.getPhongId() != null || dto.getThoiGianBatDau() != null || dto.getThoiGianKetThuc() != null) {
            Long phongId = dto.getPhongId() != null ? dto.getPhongId() : existing.getPhongChieu().getId();
            
            // Nếu update phòng
            if (dto.getPhongId() != null && !dto.getPhongId().equals(existing.getPhongChieu().getId())) {
                PhongChieu phongChieu = phongChieuRepository.findById(dto.getPhongId())
                        .orElseThrow(() -> new NotFoundException("Không tìm thấy phòng chiếu ID: " + dto.getPhongId(), 404));
                existing.setPhongChieu(phongChieu);
            }
            
            // Update thời gian
            if (dto.getThoiGianBatDau() != null) {
                existing.setThoiGianBatDau(dto.getThoiGianBatDau());
            }
            if (dto.getThoiGianKetThuc() != null) {
                existing.setThoiGianKetThuc(dto.getThoiGianKetThuc());
            }
            
            // Kiểm tra trùng (bỏ qua ID hiện tại)
            boolean thoiGianTrung = lichChieuRepository.existsThoiGianTrungExcludeId(
                    phongId,
                    id,
                    existing.getThoiGianBatDau(),
                    existing.getThoiGianKetThuc()
            );
            
            if (thoiGianTrung) {
                throw new ThoiGianChieuTrungException(existing.getPhongChieu().getTenPhong());
            }
        }
        
        // 5. Update giá vé
        if (dto.getGiaVe() != null) {
            existing.setGiaVe(dto.getGiaVe());
        }
        
        LichChieu updated = lichChieuRepository.save(existing);
        return modelMapper.map(updated, LichChieuDto.class);
    }

    @Override
    public void delete(Long id) {
        if (!lichChieuRepository.existsById(id)) {
            throw new NotFoundException("Không tìm thấy lịch chiếu ID: " + id, 404);
        }
        lichChieuRepository.deleteById(id);
    }
    
    /**
     * Validate thời gian bắt đầu phải < thời gian kết thúc
     */
    private void validateThoiGian(LichChieuDto dto) {
        if (dto.getThoiGianBatDau() != null && dto.getThoiGianKetThuc() != null) {
            if (!dto.getThoiGianBatDau().isBefore(dto.getThoiGianKetThuc())) {
                throw new ThoiGianKhongHopLeException();
            }
        }
    }
}
