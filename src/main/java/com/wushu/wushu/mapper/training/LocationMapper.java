package com.wushu.wushu.mapper.training;

import com.wushu.wushu.dto.training.LocationDto;
import com.wushu.wushu.entity.training.Location;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface LocationMapper extends BaseEntityMapper<LocationDto, Location> {
}