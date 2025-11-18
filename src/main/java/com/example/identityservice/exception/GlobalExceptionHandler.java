package com.example.identityservice.exception;

import com.example.identityservice.config.LoggingFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ApiError base(HttpStatus status, String message, String path) {
        ApiError err = new ApiError();
        err.status = status.value();
        err.error = status.getReasonPhrase();
        err.message = message;
        err.path = path;
        err.correlationId = MDC.get(LoggingFilter.CORRELATION_KEY);
        return err;
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req) {
        return new ResponseEntity<>(base(HttpStatus.NOT_FOUND, ex.getMessage(), req.getRequestURI()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        StringBuilder sb = new StringBuilder("Validation failed: ");
        for (var er : ex.getBindingResult().getAllErrors()) {
            if (er instanceof FieldError fe) {
                sb.append(fe.getField()).append(" ").append(fe.getDefaultMessage()).append("; ");
            } else {
                sb.append(er.getDefaultMessage()).append("; ");
            }
        }
        return new ResponseEntity<>(base(HttpStatus.BAD_REQUEST, sb.toString(), req.getRequestURI()), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
        return new ResponseEntity<>(base(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), req.getRequestURI()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
