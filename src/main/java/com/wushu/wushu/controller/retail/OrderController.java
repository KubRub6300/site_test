package com.wushu.wushu.controller.retail;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.controller.BaseReadController;
import com.wushu.wushu.dto.retail.OrderDto;
import com.wushu.wushu.entity.retail.Order;
import com.wushu.wushu.service.retail.OrderService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
public class OrderController extends BaseReadController<Integer, Order, OrderDto, OrderService> {

    public OrderController(OrderService service) {
        super(service);
    }
}
