package com.wushu.wushu.dto.training;

import lombok.Value;

import java.time.LocalDate;
import java.util.Set;

/**
 * DTO for {@link com.wushu.wushu.entity.training.Trainer}
 */
@Value
public class TrainerDto {
    Integer id;
    Integer userId;
    String userName;
    String bio;
    LocalDate hireDate;
    boolean active;
    Set<Integer> trainingTypeIds;
    Set<String> trainingTypeNames;
}