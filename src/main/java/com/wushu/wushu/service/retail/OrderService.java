package com.wushu.wushu.service.retail;

import com.wushu.wushu.dto.retail.OrderDto;
import com.wushu.wushu.dto.retail.ProductTypeDto;
import com.wushu.wushu.entity.retail.Order;
import com.wushu.wushu.entity.retail.ProductType;
import com.wushu.wushu.service.BaseReadService;
import com.wushu.wushu.service.BaseService;

//TODO добавить отдельный метод по формированию заказа из корзины
public interface OrderService extends BaseReadService<Integer, Order, OrderDto> {
}
