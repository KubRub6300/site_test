package com.wushu.wushu.mapper.retail;

import com.wushu.wushu.dto.retail.CartDto;
import com.wushu.wushu.entity.retail.Cart;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface CartMapper extends BaseEntityMapper<CartDto, Cart> {
    @Override
    @Mapping(source = "userId", target = "user.id")
    Cart toEntity(CartDto cartDto);

    @Override
    @InheritInverseConfiguration(name = "toEntity")
    @Mapping(source = "user.name", target = "userName")
    CartDto toDto(Cart cart);
}