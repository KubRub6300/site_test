package com.wushu.wushu.dto.training;

import com.wushu.wushu.entity.training.Hall;
import lombok.Value;

/**
 * DTO for {@link Hall}
 */
@Value
public class HallDto {
    Integer id;
    Integer locationId;
    String locationName;
    String name;
    Integer capacity;
}