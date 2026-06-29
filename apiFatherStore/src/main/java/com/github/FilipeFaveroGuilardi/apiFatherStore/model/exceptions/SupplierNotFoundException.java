package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND, reason = "Supplier not found")
public class SupplierNotFoundException extends RuntimeException {
    private final String message;
    public SupplierNotFoundException(Integer supplierId) {
        super("Supplier " + supplierId + " not found!");
        this.message = "Supplier " + supplierId + " not found!";
    }

    public SupplierNotFoundException(Integer productId, Integer supplierId) {
        super("Supplier " + supplierId + " not found for product " + productId);
        this.message = "Supplier " + supplierId + " not found for product " + productId;
    }

    public String getMessage() {
        return message;
    }
}
