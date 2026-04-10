package com.authentication.app.Auth_App.dtos;

import org.springframework.http.HttpStatus;

public record ErrorRespose(
        String message,
        HttpStatus status,
        int statusCode
) {

}
