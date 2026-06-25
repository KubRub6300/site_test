package com.wushu.wushu.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends BusinessException {
    public NotFoundException(String entityName, Object id) {
        super(entityName + " с id " + id + " не найден", HttpStatus.NOT_FOUND, "ENTITY_NOT_FOUND");
    }
}