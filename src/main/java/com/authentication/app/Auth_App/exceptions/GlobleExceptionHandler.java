package com.authentication.app.Auth_App.exceptions;

import com.authentication.app.Auth_App.dtos.ErrorRespose;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobleExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<ErrorRespose> hndleResourceNotFoundException(ResourceNotFoundException exception){
        ErrorRespose internetServerError = new ErrorRespose(exception.getMessage(), HttpStatus.NOT_FOUND, 404);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(internetServerError);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<ErrorRespose> hndleResourceNotFoundException(IllegalArgumentException exception){
        ErrorRespose internetServerErrorr = new ErrorRespose(exception.getMessage(), HttpStatus.BAD_REQUEST, 400);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(internetServerErrorr);
    }


}
