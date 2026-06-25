package com.wushu.wushu.repo.retail;

import com.wushu.wushu.entity.retail.Cart;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepo extends BaseRepo<Cart, Integer> {
}
