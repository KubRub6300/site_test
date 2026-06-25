package com.wushu.wushu.mapper.training;

import com.wushu.wushu.dto.training.TrainingTypeDto;
import com.wushu.wushu.entity.training.TrainingType;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrainingTypeMapper extends BaseEntityMapper<TrainingTypeDto, TrainingType> {
}