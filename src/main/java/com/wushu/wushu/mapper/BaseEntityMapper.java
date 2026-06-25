package com.wushu.wushu.mapper;

public interface BaseEntityMapper<D, E> {
    E toEntity(D dto);
    D toDto(E entity);
}
