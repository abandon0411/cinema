package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhimDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.Phim;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class PhimMapper {
    private final ModelMapper mapper;

    public PhimMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public PhimDto toDto(Phim entity) {
        return mapper.map(entity, PhimDto.class);
    }

    public Phim toEntity(PhimDto dto) {
        return mapper.map(dto, Phim.class);
    }
}
