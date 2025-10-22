package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.DatVeDto;

import java.util.List;

public interface DatVeService {

    List<DatVeDto> getAll();

    DatVeDto getById(Long id);

    DatVeDto create(DatVeDto dto);

    DatVeDto update(Long id, DatVeDto dto);

    void delete(Long id);
}
