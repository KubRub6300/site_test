package com.wushu.wushu.repo.retail;

import com.wushu.wushu.entity.retail.OrderItem;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepo extends BaseRepo<OrderItem, Integer> {
}
