package com.example.productapi.exception;

/** Exercice 2 : levée lorsque la quantité dépasse la limite autorisée. */
public class InvalidQuantityException extends RuntimeException {
    public InvalidQuantityException(String message) {
        super(message);
    }
}
