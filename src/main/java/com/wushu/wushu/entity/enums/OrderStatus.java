package com.wushu.wushu.entity.enums;

import lombok.Getter;

@Getter
public enum OrderStatus {
    NEW(1),
    PAID(2),
    ASSEMBLY(3),
    SHIPPED(4),
    COMPLETED(5),
    CANCELLED(6);

    private final int code;

    OrderStatus(int code) {
        this.code = code;
    }

    public static OrderStatus fromCode(int code) {
        for (OrderStatus s : values()) {
            if (s.code == code) return s;
        }
        throw new IllegalArgumentException("Unknown order status code: " + code);
    }
}