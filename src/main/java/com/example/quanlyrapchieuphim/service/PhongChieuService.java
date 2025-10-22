package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhongChieuDto;

import java.util.List;

public interface PhongChieuService {

    List<PhongChieuDto> getAll();

    PhongChieuDto getById(Long id);

    PhongChieuDto create(PhongChieuDto dto);

    PhongChieuDto update(Long id, PhongChieuDto dto);

    void delete(Long id);
}
