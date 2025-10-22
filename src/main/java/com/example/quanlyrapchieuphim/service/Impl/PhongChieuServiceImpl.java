package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhongChieuDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.PhongChieu;
import com.example.quanlyrapchieuphim.repository.PhongChieuRepository;
import com.example.quanlyrapchieuphim.service.PhongChieuService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PhongChieuServiceImpl implements PhongChieuService {

    private final PhongChieuRepository phongChieuRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PhongChieuDto> getAll() {
        return phongChieuRepository.findAll()
                .stream()
                .map(phongChieu -> modelMapper.map(phongChieu, PhongChieuDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PhongChieuDto getById(Long id) {
        PhongChieu phongChieu = phongChieuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng chiếu ID: " + id));
        return modelMapper.map(phongChieu, PhongChieuDto.class);
    }

    @Override
    public PhongChieuDto create(PhongChieuDto dto) {
        PhongChieu entity = modelMapper.map(dto, PhongChieu.class);
        PhongChieu saved = phongChieuRepository.save(entity);
        return modelMapper.map(saved, PhongChieuDto.class);
    }

    @Override
    public PhongChieuDto update(Long id, PhongChieuDto dto) {
        PhongChieu existing = phongChieuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng chiếu ID: " + id));
        modelMapper.map(dto, existing);
        PhongChieu updated = phongChieuRepository.save(existing);
        return modelMapper.map(updated, PhongChieuDto.class);
    }

    @Override
    public void delete(Long id) {
        phongChieuRepository.deleteById(id);
    }
}
