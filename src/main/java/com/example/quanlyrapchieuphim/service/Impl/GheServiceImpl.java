package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.GheDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.Ghe;
import com.example.quanlyrapchieuphim.repository.GheRepository;
import com.example.quanlyrapchieuphim.service.GheService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GheServiceImpl implements GheService {

    private final GheRepository gheRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<GheDto> getAll() {
        return gheRepository.findAll()
                .stream()
                .map(ghe -> modelMapper.map(ghe, GheDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public GheDto getById(Long id) {
        Ghe ghe = gheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ghế ID: " + id));
        return modelMapper.map(ghe, GheDto.class);
    }

    @Override
    public GheDto create(GheDto dto) {
        Ghe entity = modelMapper.map(dto, Ghe.class);
        Ghe saved = gheRepository.save(entity);
        return modelMapper.map(saved, GheDto.class);
    }

    @Override
    public GheDto update(Long id, GheDto dto) {
        Ghe existing = gheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ghế ID: " + id));
        modelMapper.map(dto, existing);
        Ghe updated = gheRepository.save(existing);
        return modelMapper.map(updated, GheDto.class);
    }

    @Override
    public void delete(Long id) {
        gheRepository.deleteById(id);
    }
}
