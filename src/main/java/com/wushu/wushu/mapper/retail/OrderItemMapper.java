package com.wushu.wushu.mapper.retail;

import com.wushu.wushu.dto.retail.OrderItemDto;
import com.wushu.wushu.entity.retail.OrderItem;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderItemMapper extends BaseEntityMapper<OrderItemDto, OrderItem> {
    @Override
    @Mapping(source = "productId", target = "product.id")
    @Mapping(source = "orderId", target = "order.id")
    OrderItem toEntity(OrderItemDto orderItemDto);

    @Override
    @InheritInverseConfiguration(name = "toEntity")
    @Mapping(source = "product.name", target = "productName")
    OrderItemDto toDto(OrderItem orderItem);
}