package com.wushu.wushu.controller.retail;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.retail.CartDto;
import com.wushu.wushu.dto.retail.CartItemDto;
import com.wushu.wushu.entity.retail.Cart;
import com.wushu.wushu.entity.retail.CartItem;
import com.wushu.wushu.service.retail.CartItemService;
import com.wushu.wushu.service.retail.CartService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart-item")
public class CartItemController extends BaseController<Integer, CartItem, CartItemDto, CartItemService> {

    public CartItemController(CartItemService service) {
        super(service);
    }
}
