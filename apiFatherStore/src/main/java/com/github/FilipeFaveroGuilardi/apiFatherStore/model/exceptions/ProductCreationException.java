package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.BAD_REQUEST)
public class ProductCreationException extends IllegalArgumentException {
    private final String message;

    public ProductCreationException(String message, String cause) {
        super(message, new Throwable(cause));
        this.message = message + ": " + cause;
    }

    public String getMessage() {
        return message;
    }
}
