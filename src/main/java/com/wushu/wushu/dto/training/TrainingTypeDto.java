package com.wushu.wushu.dto.training;

import com.wushu.wushu.entity.training.TrainingType;
import lombok.Value;

/**
 * DTO for {@link TrainingType}
 */
@Value
public class TrainingTypeDto {
    Integer id;
    String name;
    String description;
}