package com.example.Spring_Project.resource.Exceptions;

public class DatabaseException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DatabaseException (String msg){
        super(msg);

    }
    
}
