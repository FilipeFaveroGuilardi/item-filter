package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

public class ProductCreationException extends IllegalArgumentException {
    public ProductCreationException(String message, String cause) {
        super(message, new Throwable(cause));
    }
}
