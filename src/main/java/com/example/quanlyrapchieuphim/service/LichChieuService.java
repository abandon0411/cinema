package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.LichChieuDto;

import java.util.List;

public interface LichChieuService {

    List<LichChieuDto> getAll();

    LichChieuDto getById(Long id);

    LichChieuDto create(LichChieuDto dto);

    LichChieuDto update(Long id, LichChieuDto dto);

    void delete(Long id);
}
