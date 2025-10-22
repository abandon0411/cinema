package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhimDto;

import java.util.List;

public interface PhimService {

    List<PhimDto> getAll();

    PhimDto getById(Long id);

    PhimDto create(PhimDto phimDto);

    PhimDto update(Long id, PhimDto phimDto);

    void delete(Long id);
}
