package com.demo.common;

import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public String message(ApiException exception) { return exception.getMessage(); }
}
