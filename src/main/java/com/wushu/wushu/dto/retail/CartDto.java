package com.wushu.wushu.dto.retail;

import com.wushu.wushu.entity.retail.Cart;
import lombok.Value;

import java.time.OffsetDateTime;

/**
 * DTO for {@link Cart}
 */
@Value
public class CartDto {
    Integer id;
    Integer userId;
    String userName;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}