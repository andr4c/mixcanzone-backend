package com.demo.mixcanzonebackend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.demo.mixcanzonebackend.dto.PlaylistDTO;
import com.demo.mixcanzonebackend.entity.PlaylistEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlaylistMapper {
    PlaylistDTO entityToDTO(PlaylistEntity entity);
}
