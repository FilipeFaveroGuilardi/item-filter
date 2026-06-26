package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Integer id) {
        super("Product not found with id: " + id);
    }
}