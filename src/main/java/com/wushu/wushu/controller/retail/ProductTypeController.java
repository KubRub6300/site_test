package com.wushu.wushu.controller.retail;

import com.wushu.wushu.controller.BaseReadController;
import com.wushu.wushu.dto.retail.ProductTypeDto;
import com.wushu.wushu.entity.retail.ProductType;
import com.wushu.wushu.service.retail.ProductTypeService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product-type")
public class ProductTypeController extends BaseReadController<Integer, ProductType, ProductTypeDto, ProductTypeService> {

    public ProductTypeController(ProductTypeService service) {
        super(service);
    }
}
