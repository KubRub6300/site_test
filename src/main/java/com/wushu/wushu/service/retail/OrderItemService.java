package com.wushu.wushu.service.retail;

import com.wushu.wushu.dto.retail.OrderDto;
import com.wushu.wushu.dto.retail.OrderItemDto;
import com.wushu.wushu.entity.retail.Order;
import com.wushu.wushu.entity.retail.OrderItem;
import com.wushu.wushu.service.BaseReadService;
import com.wushu.wushu.service.BaseService;

public interface OrderItemService extends BaseReadService<Integer, OrderItem, OrderItemDto> {
}
