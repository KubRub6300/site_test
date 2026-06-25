package com.wushu.wushu.mapper.training;

import com.wushu.wushu.dto.training.TrainerDto;
import com.wushu.wushu.entity.training.Trainer;
import com.wushu.wushu.entity.training.TrainingType;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrainerMapper extends BaseEntityMapper<TrainerDto, Trainer> {
    @Override
    @Mapping(source = "userId", target = "user.id")
    Trainer toEntity(TrainerDto trainerDto);

    @Override
//    @Mapping(target = "trainingTypeNames", expression = "java(trainingTypesToTrainingTypeNames(trainer.getTrainingTypes()))")
    @Mapping(target = "trainingTypeIds", expression = "java(trainingTypesToTrainingTypeIds(trainer.getTrainingTypes()))")
    @Mapping(source = "user.name", target = "userName")
    @InheritInverseConfiguration(name = "toEntity")
    TrainerDto toDto(Trainer trainer);

    default Set<Integer> trainingTypesToTrainingTypeIds(Set<TrainingType> trainingTypes) {
        return trainingTypes.stream().map(TrainingType::getId).collect(Collectors.toSet());
    }

    default Set<String> trainingTypesToTrainingTypeNames(Set<TrainingType> trainingTypes) {
        return trainingTypes.stream().map(TrainingType::getName).collect(Collectors.toSet());
    }
}