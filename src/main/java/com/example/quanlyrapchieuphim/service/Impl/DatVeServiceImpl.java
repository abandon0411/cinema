package com.example.quanlyrapchieuphim.service.Impl;

import com.example.quanlyrapchieuphim.bussinessObject.dto.DatVeDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.DatVe;
import com.example.quanlyrapchieuphim.repository.DatVeRepository;
import com.example.quanlyrapchieuphim.service.DatVeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DatVeServiceImpl implements DatVeService {

    private final DatVeRepository datVeRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<DatVeDto> getAll() {
        return datVeRepository.findAll()
                .stream()
                .map(datVe -> modelMapper.map(datVe, DatVeDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public DatVeDto getById(Long id) {
        DatVe datVe = datVeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn đặt vé ID: " + id));
        return modelMapper.map(datVe, DatVeDto.class);
    }

    @Override
    public DatVeDto create(DatVeDto dto) {
        DatVe entity = modelMapper.map(dto, DatVe.class);
        DatVe saved = datVeRepository.save(entity);
        return modelMapper.map(saved, DatVeDto.class);
    }

    @Override
    public DatVeDto update(Long id, DatVeDto dto) {
        DatVe existing = datVeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn đặt vé ID: " + id));
        modelMapper.map(dto, existing);
        DatVe updated = datVeRepository.save(existing);
        return modelMapper.map(updated, DatVeDto.class);
    }

    @Override
    public void delete(Long id) {
        datVeRepository.deleteById(id);
    }
}
