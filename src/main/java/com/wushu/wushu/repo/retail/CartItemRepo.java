package com.wushu.wushu.repo.retail;

import com.wushu.wushu.entity.retail.CartItem;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepo extends BaseRepo<CartItem, Integer> {
}
