package com.wushu.wushu.controller.retail;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.retail.CartDto;
import com.wushu.wushu.entity.retail.Cart;
import com.wushu.wushu.service.retail.CartService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class CartController extends BaseController<Integer, Cart, CartDto, CartService> {

    public CartController(CartService service) {
        super(service);
    }
}
