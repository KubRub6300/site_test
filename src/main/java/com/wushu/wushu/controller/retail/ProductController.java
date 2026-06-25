package com.wushu.wushu.controller.retail;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.retail.ProductDto;
import com.wushu.wushu.entity.retail.Product;
import com.wushu.wushu.service.retail.ProductService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProductController extends BaseController<Integer, Product, ProductDto, ProductService> {

    public ProductController(ProductService service) {
        super(service);
    }
}
