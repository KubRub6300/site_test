package com.wushu.wushu.dto.media;

import lombok.Value;

import java.time.OffsetDateTime;

/**
 * DTO for {@link com.wushu.wushu.entity.media.News}
 */
@Value
public class NewsDto {
    Integer id;
    String title;
    String content;
    String imageUrl;
    Integer userId;
    String userName;
    boolean published;
    OffsetDateTime publishedAt;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}