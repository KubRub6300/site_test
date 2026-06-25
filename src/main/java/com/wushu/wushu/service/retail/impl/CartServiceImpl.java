package com.wushu.wushu.service.retail.impl;

import com.wushu.wushu.dto.retail.CartDto;
import com.wushu.wushu.entity.retail.Cart;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.retail.CartRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.retail.CartService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CartServiceImpl extends BaseServiceImpl<Integer, Cart, CartDto, CartRepo> implements CartService {
    protected CartServiceImpl(BaseEntityMapper<CartDto, Cart> mapper, CartRepo repo) {
        super(mapper, repo);
    }
}
