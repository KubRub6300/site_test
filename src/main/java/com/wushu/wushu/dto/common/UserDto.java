package com.wushu.wushu.dto.common;

import com.wushu.wushu.entity.enums.Role;
import lombok.Value;

import java.time.OffsetDateTime;

/**
 * DTO for {@link com.wushu.wushu.entity.common.User}
 */
@Value
public class UserDto {
    Integer id;
    String name;
    String surname;
    String email;
    int age;
    Role role;
    String phone;
    boolean active;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}