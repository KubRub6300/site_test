package com.wushu.wushu.mapper.media;

import com.wushu.wushu.dto.media.NewsDto;
import com.wushu.wushu.entity.media.News;
import com.wushu.wushu.mapper.BaseEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface NewsMapper extends BaseEntityMapper<NewsDto, News> {

    @Override
    NewsDto toDto(News entity);

    @Override
    News toEntity(NewsDto dto);

}