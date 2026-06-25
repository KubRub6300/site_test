package com.wushu.wushu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BaseReadService<K, E, D> {

    Page<D> findAll(Pageable pageable);

    D findById(K id);
}
