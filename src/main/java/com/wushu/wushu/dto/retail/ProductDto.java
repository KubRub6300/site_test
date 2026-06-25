package com.wushu.wushu.dto.retail;

import com.wushu.wushu.entity.retail.Product;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.Set;

/**
 * DTO for {@link Product}
 */
@Value
public class ProductDto {
    Integer id;
    String name;
    String description;
    Long price;
    int available;
    int reserved;
    boolean active;
    String imageUrl;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
    Set<Integer> typeIds;
    Set<String> typeNames;
}