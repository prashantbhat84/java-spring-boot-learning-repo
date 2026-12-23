package com.duesteer.main.DTO;

import java.time.LocalDateTime;
import java.util.Map;

public class APIErrorResponse {

    private String message;
    private Map<String, String> errors;
    private LocalDateTime timestamp;

    public APIErrorResponse(
            String message,
            Map<String, String> errors,
            LocalDateTime timestamp) {
        this.message = message;
        this.errors = errors;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}