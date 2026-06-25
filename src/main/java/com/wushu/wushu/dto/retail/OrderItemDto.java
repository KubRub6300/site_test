package com.wushu.wushu.dto.retail;

import com.wushu.wushu.entity.retail.OrderItem;
import lombok.Value;

/**
 * DTO for {@link OrderItem}
 */
@Value
public class OrderItemDto {
    Integer id;
    Integer orderId;
    Integer productId;
    String productName;
    int quantity;
    long priceAtTime;
}