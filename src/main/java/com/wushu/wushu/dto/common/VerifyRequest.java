package com.wushu.wushu.dto.common;

import lombok.Data;

@Data
public class VerifyRequest {
    private String email;
    private String code;
}