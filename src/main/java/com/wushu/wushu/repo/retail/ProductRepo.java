package com.wushu.wushu.repo.retail;

import com.wushu.wushu.entity.retail.Product;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends BaseRepo<Product, Integer> {
}
