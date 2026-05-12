package com.ecommerce.cart_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String, Object> error = new HashMap<>();

        String field = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getField();

        String message = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        error.put("code", 400);
        error.put("field", field);
        error.put("message", message);

        return error;
    }

    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleMissingField(Exception ex){

        Map<String,Object> error = new HashMap<>();
        error.put("Code", 400);
        error.put("message","Request body is invalid or missing required fields");

        return error;

    }
}
