package com.wushu.wushu.controller.retail;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.controller.BaseReadController;
import com.wushu.wushu.dto.retail.OrderItemDto;
import com.wushu.wushu.entity.retail.OrderItem;
import com.wushu.wushu.service.retail.OrderItemService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order-item")
public class OrderItemController extends BaseReadController<Integer, OrderItem, OrderItemDto, OrderItemService> {

    public OrderItemController(OrderItemService service) {
        super(service);
    }
}
