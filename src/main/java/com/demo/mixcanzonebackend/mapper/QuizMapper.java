package com.demo.mixcanzonebackend.mapper;

import org.mapstruct.Mapper;

import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.demo.mixcanzonebackend.dto.QuizDTO;
import com.demo.mixcanzonebackend.entity.QuizEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface QuizMapper {
    QuizMapper INSTANCE = Mappers.getMapper(QuizMapper.class);

    QuizDTO entityToDTO(QuizEntity entity);

    QuizEntity dtoToEntity(QuizDTO dto);
}
