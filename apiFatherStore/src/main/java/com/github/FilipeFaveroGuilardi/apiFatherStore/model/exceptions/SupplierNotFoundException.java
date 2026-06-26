package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

public class SupplierNotFoundException extends RuntimeException {
    public SupplierNotFoundException(Integer supplierId) {
        super("Supplier " + supplierId + " not found!");
    }

    public SupplierNotFoundException(Integer productId, Integer supplierId) {
        super("Supplier " + supplierId + " not found for product " + productId);
    }
}
