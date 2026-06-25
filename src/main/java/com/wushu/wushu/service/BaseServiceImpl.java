package com.wushu.wushu.service;

import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


public class BaseServiceImpl<K, E, D, R extends BaseRepo<E, K>> implements BaseService<K, E, D> {
    private final BaseEntityMapper<D, E> mapper;
    private final R repo;

    protected BaseServiceImpl(BaseEntityMapper<D, E> mapper, R repo) {
        this.mapper = mapper;
        this.repo = repo;
    }

    @Override
    public Page<D> findAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public D findById(K id) {
        return mapper.toDto(repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id))));
    }

    @Override
    public D save(D dto) {
        E entity = mapper.toEntity(dto);
        E entityAfterSave = repo.saveAndFlush(entity);
        return mapper.toDto(entityAfterSave);
    }

    @Override
    public D update(D dto) {
        E entity = mapper.toEntity(dto);
        E entityAfterSave = repo.saveAndFlush(entity);
        return mapper.toDto(entityAfterSave);
    }

    @Override
    public void delete(K id) {
        repo.deleteById(id);
    }
}
