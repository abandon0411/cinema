package com.example.quanlyrapchieuphim.service;

import com.example.quanlyrapchieuphim.bussinessObject.dto.KhachHangDto;

import java.util.List;

public interface KhachHangService {

    List<KhachHangDto> getAll();

    KhachHangDto getById(Long id);

    KhachHangDto create(KhachHangDto dto);

    KhachHangDto update(Long id, KhachHangDto dto);

    void delete(Long id);
}
