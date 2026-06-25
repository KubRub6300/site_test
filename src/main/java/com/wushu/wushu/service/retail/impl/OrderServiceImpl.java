package com.wushu.wushu.service.retail.impl;

import com.wushu.wushu.dto.retail.OrderDto;
import com.wushu.wushu.entity.retail.Order;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.retail.OrderRepo;
import com.wushu.wushu.service.BaseReadServiceImpl;
import com.wushu.wushu.service.retail.OrderService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OrderServiceImpl extends BaseReadServiceImpl<Integer, Order, OrderDto, OrderRepo> implements OrderService {
    protected OrderServiceImpl(BaseEntityMapper<OrderDto, Order> mapper, OrderRepo repo) {
        super(mapper, repo);
    }
}
