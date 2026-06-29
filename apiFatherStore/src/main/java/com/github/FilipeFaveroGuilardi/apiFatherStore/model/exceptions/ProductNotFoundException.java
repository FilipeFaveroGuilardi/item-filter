package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND, reason = "Product not found")
public class ProductNotFoundException extends RuntimeException {
    private final String message;
    public ProductNotFoundException(Integer id) {
        super("Product not found with id: " + id);

        this.message = "Product not found with id: " + id;
    }

    public String getMessage() {
        return message;
    }
}
