package com.wushu.wushu.entity.enums;

import lombok.Getter;

@Getter
public enum Role {
    STUDENT(1),
    TRAINER(2),
    ADMIN(3);

    private final int code;

    Role(int code) {
        this.code = code;
    }

    public static Role fromCode(int code) {
        for (Role r : values()) {
            if (r.code == code) return r;
        }
        throw new IllegalArgumentException("Unknown role code: " + code);
    }
}