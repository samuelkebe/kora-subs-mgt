package com.itcentrex.adapters.exceptions;

public class BadRequestException extends RuntimeException {

    private static final long serialVersionUID = -363078757196653173L;

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Exception ex) {
        super(message, ex);
    }
}
