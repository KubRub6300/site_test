package com.wushu.wushu.service.retail.impl;

import com.wushu.wushu.dto.retail.OrderItemDto;
import com.wushu.wushu.entity.retail.OrderItem;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.retail.OrderItemRepo;
import com.wushu.wushu.service.BaseReadServiceImpl;
import com.wushu.wushu.service.retail.OrderItemService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OrderItemServiceImpl extends BaseReadServiceImpl<Integer, OrderItem, OrderItemDto, OrderItemRepo>
        implements OrderItemService {
    protected OrderItemServiceImpl(BaseEntityMapper<OrderItemDto, OrderItem> mapper, OrderItemRepo repo) {
        super(mapper, repo);
    }
}
