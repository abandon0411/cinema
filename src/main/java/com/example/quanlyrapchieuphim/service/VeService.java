package com.example.quanlyrapchieuphim.service;
import com.example.quanlyrapchieuphim.bussinessObject.dto.VeDto;

import java.util.List;

public interface VeService {

    List<VeDto> getAll();

    VeDto getById(Long id);

    VeDto create(VeDto dto);

    VeDto update(Long id, VeDto dto);

    void delete(Long id);
}
