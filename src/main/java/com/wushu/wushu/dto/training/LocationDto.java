package com.wushu.wushu.dto.training;

import com.wushu.wushu.entity.training.Location;
import lombok.Value;

/**
 * DTO for {@link Location}
 */
@Value
public class LocationDto {
    Integer id;
    String name;
    String address;
    String phone;
    String email;
    boolean active;
}