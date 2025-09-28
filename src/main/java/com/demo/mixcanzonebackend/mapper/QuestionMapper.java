package com.demo.mixcanzonebackend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.demo.mixcanzonebackend.dto.QuestionDTO;
import com.demo.mixcanzonebackend.entity.QuestionEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface QuestionMapper {
    QuestionMapper INSTANCE = Mappers.getMapper(QuestionMapper.class);

    QuestionDTO entityToDTO(QuestionEntity entity);

    QuestionEntity dtoToEntity(QuestionDTO dto);
}
