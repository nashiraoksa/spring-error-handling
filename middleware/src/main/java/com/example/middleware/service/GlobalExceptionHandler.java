package com.example.middleware.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
// import org.springframework.http.HttpMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.middleware.dto.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String err, String msg, String path){
        ErrorResponse body = new ErrorResponse();
        body.setStatus(status.value());
        body.setError(err);
        body.setMessage(msg);
        body.setPath(path);
        return new ResponseEntity<>(body,new HttpHeaders(),status);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleMalFormed(HttpMessageNotReadableException ex, HttpServletRequest req){
        log.warn("400 {} - JSON tidak sesuai: {}", req.getRequestURI(), ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "JSON tidak sesuai", "Data JSON tidak dapat dibaca", req.getRequestURI());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex, HttpServletRequest req){
        log.warn("500 {} - Terjadi Error yang tidak diketahui {}", req.getRequestURI(), ex.getMessage());
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Terjadi Error", ex.getMessage(), req.getRequestURI());
    }

}
