package com.pragma.serviceStock.configuration.exceptionhandler;

import com.pragma.serviceStock.domain.exception.*;
import com.pragma.serviceStock.configuration.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class ControllerAdvisor {

    // Existing handlers...

    @ExceptionHandler(DuplicateCategoriaException.class)
    public ResponseEntity<ExceptionResponse> handleDuplicateCategoriaException(DuplicateCategoriaException exception) {
        return ResponseEntity.badRequest().body(new ExceptionResponse(
                exception.getMessage(),
                HttpStatus.BAD_REQUEST.toString(),
                LocalDateTime.now()));
    }
}
