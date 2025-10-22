package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.KhachHangDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.KhachHang;
import com.example.quanlyrapchieuphim.repository.KhachHangRepository;
import com.example.quanlyrapchieuphim.service.KhachHangService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KhachHangServiceImpl implements KhachHangService {

    private final KhachHangRepository khachHangRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<KhachHangDto> getAll() {
        return khachHangRepository.findAll()
                .stream()
                .map(khachHang -> modelMapper.map(khachHang, KhachHangDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public KhachHangDto getById(Long id) {
        KhachHang khachHang = khachHangRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng ID: " + id));
        return modelMapper.map(khachHang, KhachHangDto.class);
    }

    @Override
    public KhachHangDto create(KhachHangDto dto) {
        KhachHang entity = modelMapper.map(dto, KhachHang.class);
        KhachHang saved = khachHangRepository.save(entity);
        return modelMapper.map(saved, KhachHangDto.class);
    }

    @Override
    public KhachHangDto update(Long id, KhachHangDto dto) {
        KhachHang existing = khachHangRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng ID: " + id));
        modelMapper.map(dto, existing);
        KhachHang updated = khachHangRepository.save(existing);
        return modelMapper.map(updated, KhachHangDto.class);
    }

    @Override
    public void delete(Long id) {
        khachHangRepository.deleteById(id);
    }
}
