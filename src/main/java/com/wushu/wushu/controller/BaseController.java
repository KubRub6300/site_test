package com.wushu.wushu.controller;

import com.wushu.wushu.service.BaseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.*;


public class BaseController<K, E, D, S extends BaseService<K, E, D>  > {

    private final S service;

    public BaseController(S service) {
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

    @PostMapping
    public D create(@RequestBody D dto) {
        return service.save(dto);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable K id) {
        service.delete(id);
    }
}
