package com.wushu.wushu.service.retail;

import com.wushu.wushu.dto.retail.CartItemDto;
import com.wushu.wushu.dto.retail.OrderItemDto;
import com.wushu.wushu.entity.retail.CartItem;
import com.wushu.wushu.entity.retail.OrderItem;
import com.wushu.wushu.service.BaseService;

public interface CartItemService extends BaseService<Integer, CartItem, CartItemDto> {
}
