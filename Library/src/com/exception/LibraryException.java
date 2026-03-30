package com.exception;

public class LibraryException extends Exception{
    /**
     * constructor accepts custom error message
     */
    public LibraryException(String message){
        super(message);
    }
}

