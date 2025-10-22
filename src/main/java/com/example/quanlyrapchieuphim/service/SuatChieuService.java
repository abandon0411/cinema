package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.SuatChieuDto;
import java.util.List;

public interface SuatChieuService {
    SuatChieuDto create(SuatChieuDto dto);
    SuatChieuDto update(Long id, SuatChieuDto dto);
    void delete(Long id);
    SuatChieuDto getById(Long id);
    List<SuatChieuDto> getAll();
}
