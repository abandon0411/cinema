package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.VeDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.Ve;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class VeMapper {
    private final ModelMapper mapper;
    public VeMapper(ModelMapper mapper) { this.mapper = mapper; }

    public VeDto toDto(Ve entity) {
        return mapper.map(entity, VeDto.class);
    }

    public Ve toEntity(VeDto dto) {
        return mapper.map(dto, Ve.class);
    }
}
