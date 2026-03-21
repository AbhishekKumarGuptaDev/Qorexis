package com.qorexis.qorexis.common;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public Map<String, Object> handleResponseStatusException(ResponseStatusException ex) {

        Map<String, Object> error = new HashMap<>();

        error.put("success", false);
        error.put("message", ex.getReason());
        error.put("status", ex.getStatusCode().value());

        return error;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public Map<String, Object> handleAccessDeniedException(AccessDeniedException ex) {

        Map<String, Object> error = new HashMap<>();

        error.put("success", false);
        error.put("message", "Access Denied");
        error.put("status", HttpStatus.FORBIDDEN.value());

        return error;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, Object> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String, Object> error = new HashMap<>();

        error.put("success", false);
        error.put("message",
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage());
        error.put("status", HttpStatus.BAD_REQUEST.value());

        return error;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleGenericException(Exception ex) {

        ex.printStackTrace();  

        Map<String, Object> error = new HashMap<>();

        error.put("success", false);
        error.put("message", ex.getMessage());
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

        return error;
    }
}