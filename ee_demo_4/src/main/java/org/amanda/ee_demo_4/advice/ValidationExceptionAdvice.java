package org.amanda.ee_demo_4.advice;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class ValidationExceptionAdvice {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ValidationFieldError>> validationErrorHandler(MethodArgumentNotValidException e) {
        List<ValidationFieldError> errorList = e.getBindingResult().getFieldErrors()
                .stream()
                .map(fieldError -> new ValidationFieldError(fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();

        log.warn("Validation error occurred {} ", errorList );

        return ResponseEntity.badRequest().body(errorList);
    }
}
