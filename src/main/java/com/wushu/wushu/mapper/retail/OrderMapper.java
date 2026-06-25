package com.wushu.wushu.mapper.retail;

import com.wushu.wushu.dto.retail.OrderDto;
import com.wushu.wushu.entity.retail.Order;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper extends BaseEntityMapper<OrderDto, Order> {
    @Override
    @Mapping(source = "userId", target = "user.id")
    Order toEntity(OrderDto orderDto);

    @Override
    @InheritInverseConfiguration(name = "toEntity")
    @Mapping(source = "user.name", target = "userName")
    OrderDto toDto(Order order);
}