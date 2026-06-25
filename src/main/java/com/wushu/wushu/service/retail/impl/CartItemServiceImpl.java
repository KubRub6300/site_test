package com.wushu.wushu.service.retail.impl;

import com.wushu.wushu.dto.retail.CartItemDto;
import com.wushu.wushu.entity.retail.CartItem;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.retail.CartItemRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.retail.CartItemService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CartItemServiceImpl extends BaseServiceImpl<Integer, CartItem, CartItemDto, CartItemRepo>
        implements CartItemService {
    protected CartItemServiceImpl(BaseEntityMapper<CartItemDto, CartItem> mapper, CartItemRepo repo) {
        super(mapper, repo);
    }
}
