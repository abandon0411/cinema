package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.VeDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.*;
import com.example.quanlyrapchieuphim.middleware.exception.*;
import com.example.quanlyrapchieuphim.repository.*;
import com.example.quanlyrapchieuphim.service.VeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VeServiceImpl implements VeService {

    private final VeRepository veRepository;
    private final LichChieuRepository lichChieuRepository;
    private final GheRepository gheRepository;
    private final KhachHangRepository khachHangRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<VeDto> getAll() {
        return veRepository.findAll()
                .stream()
                .map(ve -> modelMapper.map(ve, VeDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public VeDto getById(Long id) {
        Ve ve = veRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy vé ID: " + id, 404));
        return modelMapper.map(ve, VeDto.class);
    }

    @Override
    @Transactional
    public VeDto create(VeDto dto) {
        // 1. Kiểm tra lịch chiếu tồn tại
        LichChieu lichChieu = lichChieuRepository.findById(dto.getLichChieuId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy lịch chiếu ID: " + dto.getLichChieuId(), 404));
        
        // 2. Kiểm tra ghế tồn tại
        Ghe ghe = gheRepository.findById(dto.getGheId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy ghế ID: " + dto.getGheId(), 404));
        
        // 3. Kiểm tra ghế có khả dụng không (trangThai = true)
        if (!ghe.getTrangThai()) {
            throw new BadRequestException("Ghế " + ghe.getSoGhe() + " đang bảo trì, không thể đặt!", 400);
        }
        
        // 4. Kiểm tra ghế đã được đặt chưa cho lịch chiếu này
        boolean daDat = veRepository.existsByLichChieuAndGheAndDaDat(dto.getLichChieuId(), dto.getGheId());
        if (daDat) {
            throw new GheDaDatException(ghe.getSoGhe());
        }
        
        // 5. Tính giá vé tự động (VIP = 1.5x giá thường)
        double giaVe = calculateGiaVe(lichChieu.getGiaVe(), ghe.getLoaiGhe());
        
        // 6. Tạo vé
        Ve ve = new Ve();
        ve.setLichChieu(lichChieu);
        ve.setGhe(ghe);
        ve.setGiaVe(giaVe);
        ve.setTrangThai("Chưa đặt"); // Mặc định chưa đặt
        
        // 7. Nếu có khách hàng, set luôn
        if (dto.getKhachHangId() != null) {
            KhachHang khachHang = khachHangRepository.findById(dto.getKhachHangId())
                    .orElseThrow(() -> new NotFoundException("Không tìm thấy khách hàng ID: " + dto.getKhachHangId(), 404));
            ve.setKhachHang(khachHang);
            ve.setTrangThai("Đã đặt");
        }
        
        Ve saved = veRepository.save(ve);
        return modelMapper.map(saved, VeDto.class);
    }

    @Override
    @Transactional
    public VeDto update(Long id, VeDto dto) {
        Ve existing = veRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy vé ID: " + id, 404));
        
        // Nếu update khách hàng -> đổi trạng thái thành "Đã đặt"
        if (dto.getKhachHangId() != null && existing.getKhachHang() == null) {
            KhachHang khachHang = khachHangRepository.findById(dto.getKhachHangId())
                    .orElseThrow(() -> new NotFoundException("Không tìm thấy khách hàng ID: " + dto.getKhachHangId(), 404));
            existing.setKhachHang(khachHang);
            existing.setTrangThai("Đã đặt");
        }
        
        // Update giá vé nếu có
        if (dto.getGiaVe() != null) {
            existing.setGiaVe(dto.getGiaVe());
        }
        
        Ve updated = veRepository.save(existing);
        return modelMapper.map(updated, VeDto.class);
    }

    @Override
    public void delete(Long id) {
        if (!veRepository.existsById(id)) {
            throw new NotFoundException("Không tìm thấy vé ID: " + id, 404);
        }
        veRepository.deleteById(id);
    }
    
    /**
     * Tính giá vé tự động dựa trên loại ghế
     * VIP = 1.5x giá thường
     */
    private double calculateGiaVe(Double giaCoSo, String loaiGhe) {
        if ("VIP".equalsIgnoreCase(loaiGhe)) {
            return giaCoSo * 1.5;
        }
        return giaCoSo;
    }
}
