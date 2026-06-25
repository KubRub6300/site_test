package com.wushu.wushu.controller;

import com.wushu.wushu.service.BaseReadService;
import com.wushu.wushu.service.BaseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;


public class BaseReadController<K, E, D, S extends BaseReadService<K, E, D>  > {

    private final S service;

    public BaseReadController(S service) {
        this.service = service;
    }


    @GetMapping
    public PagedModel<D> getAll(Pageable pageable) {
        Page<D> users = service.findAll(pageable);
        return new PagedModel<>(users);
    }

    @GetMapping("/{id}")
    public D getOne(@PathVariable K id) {
        return service.findById(id);
    }
}
