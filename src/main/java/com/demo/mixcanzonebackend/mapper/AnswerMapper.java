package com.demo.mixcanzonebackend.mapper;

import org.mapstruct.Mapper;

import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.demo.mixcanzonebackend.dto.AnswerDTO;
import com.demo.mixcanzonebackend.entity.AnswerEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AnswerMapper {
    AnswerMapper INSTANCE = Mappers.getMapper(AnswerMapper.class);

    @Mapping(target = "genreTag", source = "genreTag")
    AnswerDTO entityToDTO(AnswerEntity entity);

    @Mapping(target = "genreTag", source = "genreTag")
    AnswerEntity dtoToEntity(AnswerDTO dto);

}
