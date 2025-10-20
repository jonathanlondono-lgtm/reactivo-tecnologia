package com.reactivo.tecnology.domain.exceptions;

public class NameInvalidException extends RuntimeException {
    public NameInvalidException(String message) {
        super(message);
    }
}