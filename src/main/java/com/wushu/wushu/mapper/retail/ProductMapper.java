package com.wushu.wushu.mapper.retail;

import com.wushu.wushu.dto.retail.ProductDto;
import com.wushu.wushu.entity.retail.Product;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper extends BaseEntityMapper<ProductDto, Product> {
}