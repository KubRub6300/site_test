package com.wushu.wushu.mapper.training;

import com.wushu.wushu.dto.training.HallDto;
import com.wushu.wushu.entity.training.Hall;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface HallMapper extends BaseEntityMapper<HallDto, Hall> {
    @Override
    @Mapping(source = "locationId", target = "location.id")
    Hall toEntity(HallDto hallDto);

    @Override
    @InheritInverseConfiguration(name = "toEntity")
    @Mapping(source = "location.name", target = "locationName")
    HallDto toDto(Hall hall);
}