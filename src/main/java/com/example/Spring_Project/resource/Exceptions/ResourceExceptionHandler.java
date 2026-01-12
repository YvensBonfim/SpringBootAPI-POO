package com.example.Spring_Project.resource.Exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.Spring_Project.Services.exceptions.ResourceNotfFoundExceptions;


import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ResourceExceptionHandler {

    @ExceptionHandler(ResourceNotfFoundExceptions.class)
    public ResponseEntity <StandardError> resourceNotFound (ResourceNotfFoundExceptions e , HttpServletRequest request){

        String error = "resource not found";
        HttpStatus status = HttpStatus.NOT_FOUND;
        StandardError err = new StandardError(Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(err);



    }
    
    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity <StandardError> database (DatabaseException e , HttpServletRequest request){

        String error = "Database error";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        StandardError err = new StandardError(Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(err);



    }


    
}
