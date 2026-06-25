package com.wushu.wushu.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private int status;
    private String errorCode;
    private String message;
    private Instant timestamp;
    private Map<String, String> errors;

    public ErrorResponse(int status, String errorCode, String message, Instant timestamp) {
        this(status, errorCode, message, timestamp, null);
    }
}