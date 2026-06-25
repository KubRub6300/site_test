package com.wushu.wushu.dto.retail;

import com.wushu.wushu.entity.retail.CartItem;
import lombok.Value;

import java.time.OffsetDateTime;

/**
 * DTO for {@link CartItem}
 */
@Value
public class CartItemDto {
    Integer id;
    Integer cartId;
    Integer productId;
    String productName;
    Long productPrice;
    int quantity;
    OffsetDateTime addedAt;
}