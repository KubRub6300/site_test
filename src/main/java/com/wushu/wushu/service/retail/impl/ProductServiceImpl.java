package com.wushu.wushu.service.retail.impl;

import com.wushu.wushu.dto.retail.ProductDto;
import com.wushu.wushu.entity.retail.Product;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.retail.ProductRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.retail.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ProductServiceImpl extends BaseServiceImpl<Integer, Product, ProductDto, ProductRepo> implements ProductService {
    protected ProductServiceImpl(BaseEntityMapper<ProductDto, Product> mapper, ProductRepo repo) {
        super(mapper, repo);
    }
}
