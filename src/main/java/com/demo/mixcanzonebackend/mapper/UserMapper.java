package com.demo.mixcanzonebackend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.demo.mixcanzonebackend.dto.UserDTO;
import com.demo.mixcanzonebackend.entity.UserEntity;
import com.demo.mixcanzonebackend.dto.UserProfileDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    UserDTO entityToDTO(UserEntity entity);

    UserProfileDTO entityToUserProfileDTO(UserEntity entity);

    UserEntity dtoToEntity(UserDTO userDTO);
}
