package com.wushu.wushu.mapper.common;

import com.wushu.wushu.dto.common.UserDto;
import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper extends BaseEntityMapper<UserDto, User> {

    @Override
    UserDto toDto(User user);

    @Override
    User toEntity(UserDto dto);

}