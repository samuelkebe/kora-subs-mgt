package com.itcentrex.adapters.exceptions;

/**
 * @author ITCENTREX
 */
public class ApplicationAuthenticationException extends RuntimeException {

    private static final long serialVersionUID = 6878638528962614247L;

    public ApplicationAuthenticationException(String message) {
        super(message);
    }

    public ApplicationAuthenticationException(String message, Throwable ex) {
        super(message, ex);
    }
}
