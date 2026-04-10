package com.authentication.app.Auth_App.exceptions;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
        super(message);
    }
    public ResourceNotFoundException(){
        System.out.println("Resource Not Found !!");
    }
}
