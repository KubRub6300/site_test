package com.wushu.wushu.mapper.training;

import com.wushu.wushu.dto.training.ScheduleDto;
import com.wushu.wushu.entity.training.Schedule;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ScheduleMapper extends BaseEntityMapper<ScheduleDto, Schedule> {
    @Override
    @Mapping(source = "trainingTypeId", target = "trainingType.id")
    @Mapping(source = "trainerUserId", target = "trainer.user.id")
    @Mapping(source = "trainerId", target = "trainer.id")
    @Mapping(source = "hallId", target = "hall.id")
    Schedule toEntity(ScheduleDto scheduleDto);

    @Override
    @InheritInverseConfiguration(name = "toEntity")
    @Mapping(source = "trainingType.name", target = "trainingTypeName")
    @Mapping(source = "trainer.user.name", target = "trainerUserName")
    @Mapping(source = "hall.name", target = "hallName")

    ScheduleDto toDto(Schedule schedule);
}