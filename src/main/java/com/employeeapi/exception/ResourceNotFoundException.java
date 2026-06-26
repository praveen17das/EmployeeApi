package com.employeeapi.exception;

public class ResourceNotFoundException extends RuntimeException{

// custom exception
    public ResourceNotFoundException (String message){
        super(message );
    }
}
