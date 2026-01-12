package com.example.Spring_Project.Services.exceptions;

public class ResourceNotfFoundExceptions extends RuntimeException {
    private static final long serialVersionUID = 1L;


    public ResourceNotfFoundExceptions (Object id){
        super("resorce not foud. Id" + id);
    }
    
}
