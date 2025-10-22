package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhongChieuDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.PhongChieu;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class PhongChieuMapper {
    private final ModelMapper mapper;
    public PhongChieuMapper(ModelMapper mapper) { this.mapper = mapper; }

    public PhongChieuDto toDto(PhongChieu entity) {
        return mapper.map(entity, PhongChieuDto.class);
    }

    public PhongChieu toEntity(PhongChieuDto dto) {
        return mapper.map(dto, PhongChieu.class);
    }
}
