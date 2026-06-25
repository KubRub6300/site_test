package com.wushu.wushu.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface  BaseService<K, E, D> {

    Page<D> findAll(Pageable pageable);

    D findById(K id);

    D save(D dto);

    D update(D dto);

    void delete(K id);
}
