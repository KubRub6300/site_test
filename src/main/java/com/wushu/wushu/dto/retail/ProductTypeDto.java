package com.wushu.wushu.dto.retail;

import com.wushu.wushu.entity.retail.ProductType;
import lombok.Value;

/**
 * DTO for {@link ProductType}
 */
@Value
public class ProductTypeDto {
    Integer id;
    String name;
    String description;
}