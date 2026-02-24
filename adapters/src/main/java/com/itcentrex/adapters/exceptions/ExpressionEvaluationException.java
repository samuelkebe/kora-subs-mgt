package com.itcentrex.adapters.exceptions;

public class ExpressionEvaluationException extends RuntimeException {

    private static final long serialVersionUID = 7567715988288003928L;

    public ExpressionEvaluationException(String message) {
        super(message);
    }

    public ExpressionEvaluationException(String message, Exception ex) {
        super(message, ex);
    }
}
