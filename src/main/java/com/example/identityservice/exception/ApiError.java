package com.example.identityservice.exception;

import java.time.Instant;

public class ApiError {
    public String timestamp = Instant.now().toString();
    public int status;
    public String error;
    public String message;
    public String path;
    public String correlationId;
}
