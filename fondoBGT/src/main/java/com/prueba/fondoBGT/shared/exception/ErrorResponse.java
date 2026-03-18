package com.prueba.fondoBGT.shared.exception;

import java.time.LocalDateTime;

public class ErrorResponse {

    private LocalDateTime timestamp;
    private String message;
    private String code;
    private Object details;

    public ErrorResponse(String message, String code, Object details) {
        this.timestamp = LocalDateTime.now();
        this.message = message;
        this.code = code;
        this.details = details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getCode() {
        return code;
    }

    public Object getDetails() {
        return details;
    }
}
