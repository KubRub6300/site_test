package com.wushu.wushu.dto.retail;

import com.wushu.wushu.entity.enums.OrderStatus;
import com.wushu.wushu.entity.retail.Order;
import lombok.Value;

import java.time.OffsetDateTime;

/**
 * DTO for {@link Order}
 */
@Value
public class OrderDto {
    Integer id;
    Integer userId;
    String userName;
    String orderNumber;
    OrderStatus status;
    long totalAmount;
    String deliveryAddress;
    String comment;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}