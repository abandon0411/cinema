package com.example.quanlyrapchieuphim.mapper;

import com.example.quanlyrapchieuphim.bussinessObject.dto.GheDto;
import com.example.quanlyrapchieuphim.bussinessObject.model.Ghe;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class GheMapper {
    private final ModelMapper mapper;
    public GheMapper(ModelMapper mapper) { this.mapper = mapper; }

    public GheDto toDto(Ghe entity) {
        return mapper.map(entity, GheDto.class);
    }

    public Ghe toEntity(GheDto dto) {
        return mapper.map(dto, Ghe.class);
    }
}
