package com.learning.springpractice;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {

    private int code;
    private String message;
    private LocalDateTime timestamp;
    private List<String> errors;

    public ErrorResponse(int code, String message){
        this.code = code;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(int code, String message, List<String> errors){
        this(code, message);
        this.errors = errors;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<String> getErrors() {
        return errors;
    }
}
