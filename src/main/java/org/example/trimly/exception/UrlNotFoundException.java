package org.example.trimly.exception;


public class UrlNotFoundException extends RuntimeException {


    public UrlNotFoundException(String message) {
        super(message);
    }
}
