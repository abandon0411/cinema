package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.DatVeDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.DatVe;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class DatVeMapper {
    private final ModelMapper mapper;
    public DatVeMapper(ModelMapper mapper) { this.mapper = mapper; }

    public DatVeDto toDto(DatVe entity) {
        return mapper.map(entity, DatVeDto.class);
    }

    public DatVe toEntity(DatVeDto dto) {
        return mapper.map(dto, DatVe.class);
    }
}
