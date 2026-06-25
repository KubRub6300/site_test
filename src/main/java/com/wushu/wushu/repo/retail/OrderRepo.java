package com.wushu.wushu.repo.retail;

import com.wushu.wushu.entity.retail.Order;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends BaseRepo<Order, Integer> {
}
