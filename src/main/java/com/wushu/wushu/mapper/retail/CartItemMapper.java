package com.wushu.wushu.mapper.retail;

import com.wushu.wushu.dto.retail.CartItemDto;
import com.wushu.wushu.entity.retail.CartItem;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface CartItemMapper extends BaseEntityMapper<CartItemDto, CartItem> {
    @Override
    @Mapping(source = "productId", target = "product.id")
    @Mapping(source = "cartId", target = "cart.id")
    CartItem toEntity(CartItemDto cartItemDto);

    @Override
    @InheritInverseConfiguration(name = "toEntity")
    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "product.price", target = "productPrice")
    CartItemDto toDto(CartItem cartItem);
}