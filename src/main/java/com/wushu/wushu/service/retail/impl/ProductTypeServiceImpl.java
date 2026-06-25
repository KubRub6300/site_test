package com.wushu.wushu.service.retail.impl;

import com.wushu.wushu.dto.retail.ProductTypeDto;
import com.wushu.wushu.entity.retail.ProductType;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.retail.ProductTypeRepo;
import com.wushu.wushu.service.BaseReadServiceImpl;
import com.wushu.wushu.service.retail.ProductTypeService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ProductTypeServiceImpl extends BaseReadServiceImpl<Integer, ProductType, ProductTypeDto, ProductTypeRepo>
        implements ProductTypeService {
    protected ProductTypeServiceImpl(BaseEntityMapper<ProductTypeDto, ProductType> mapper, ProductTypeRepo repo) {
        super(mapper, repo);
    }
}
