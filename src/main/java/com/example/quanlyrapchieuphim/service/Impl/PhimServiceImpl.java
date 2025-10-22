package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhimDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.Phim;
import com.example.quanlyrapchieuphim.repository.PhimRepository;
import com.example.quanlyrapchieuphim.service.PhimService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PhimServiceImpl implements PhimService {

    private final PhimRepository phimRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PhimDto> getAll() {
        return phimRepository.findAll()
                .stream()
                .map(phim -> modelMapper.map(phim, PhimDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PhimDto getById(Long id) {
        Phim phim = phimRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phim với ID: " + id));
        return modelMapper.map(phim, PhimDto.class);
    }

    @Override
    public PhimDto create(PhimDto phimDto) {
        Phim entity = modelMapper.map(phimDto, Phim.class);
        Phim saved = phimRepository.save(entity);
        return modelMapper.map(saved, PhimDto.class);
    }

    @Override
    public PhimDto update(Long id, PhimDto phimDto) {
        Phim existing = phimRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phim với ID: " + id));
        modelMapper.map(phimDto, existing);
        Phim updated = phimRepository.save(existing);
        return modelMapper.map(updated, PhimDto.class);
    }

    @Override
    public void delete(Long id) {
        phimRepository.deleteById(id);
    }
}
