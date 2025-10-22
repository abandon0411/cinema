package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.GheDto;

import java.util.List;

public interface GheService {

    List<GheDto> getAll();

    GheDto getById(Long id);

    GheDto create(GheDto dto);

    GheDto update(Long id, GheDto dto);

    void delete(Long id);
}
