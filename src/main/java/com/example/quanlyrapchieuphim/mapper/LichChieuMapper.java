package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.LichChieuDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.LichChieu;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class LichChieuMapper {
    private final ModelMapper mapper;
    public LichChieuMapper(ModelMapper mapper) { this.mapper = mapper; }

    public LichChieuDto toDto(LichChieu entity) {
        return mapper.map(entity, LichChieuDto.class);
    }

    public LichChieu toEntity(LichChieuDto dto) {
        return mapper.map(dto, LichChieu.class);
    }
}
