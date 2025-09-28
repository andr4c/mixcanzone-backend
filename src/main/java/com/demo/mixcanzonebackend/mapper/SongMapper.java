package com.demo.mixcanzonebackend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.demo.mixcanzonebackend.dto.SongDTO;
import com.demo.mixcanzonebackend.entity.SongEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SongMapper {
    SongMapper INSTANCE = Mappers.getMapper(SongMapper.class);

    SongDTO entityToDTO(SongEntity entity);

    SongEntity dtoToEntity(SongDTO dto);
}
