package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.KhachHangDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.KhachHang;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class KhachHangMapper {
    private final ModelMapper mapper;
    public KhachHangMapper(ModelMapper mapper) { this.mapper = mapper; }

    public KhachHangDto toDto(KhachHang entity) {
        return mapper.map(entity, KhachHangDto.class);
    }

    public KhachHang toEntity(KhachHangDto dto) {
        return mapper.map(dto, KhachHang.class);
    }
}
