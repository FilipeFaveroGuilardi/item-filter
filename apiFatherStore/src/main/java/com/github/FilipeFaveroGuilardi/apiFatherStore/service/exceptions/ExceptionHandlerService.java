package com.github.FilipeFaveroGuilardi.apiFatherStore.service.exceptions;

import java.time.Instant;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.ProductCreationException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.ProductNotFoundException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.SupplierNotFoundException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.result.ErrorResult;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerService {
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResult> handleProductNotFoundException(ProductNotFoundException exception) {
		ErrorResult error = new ErrorResult("Product not found!", Instant.now(), HttpStatus.NOT_FOUND);
		error.addErrorToErrors(exception.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	@ExceptionHandler(ProductCreationException.class)
	public ResponseEntity<ErrorResult> handleProductCreationException(ProductCreationException exception) {
		ErrorResult error = new ErrorResult(
			"Invalid parameter in Product creation", 
			Instant.now(), 
			HttpStatus.BAD_REQUEST
		);
		error.addErrorToErrors(exception.getMessage());
		error.addErrorToErrors(exception.getCause().toString());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	@ExceptionHandler(SupplierNotFoundException.class)
	public ResponseEntity<ErrorResult> handleSupplierNotFoundException(SupplierNotFoundException exception) {
		ErrorResult error = new ErrorResult("Supplier not found!", Instant.now(), HttpStatus.NOT_FOUND);
		error.addErrorToErrors(exception.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ErrorResult> handleUnexpectedExceptionsAndErrors(RuntimeException exception) {
		ErrorResult error = new ErrorResult("Unexpected Error", Instant.now(), HttpStatus.INTERNAL_SERVER_ERROR);
		error.addErrorToErrors(exception.getMessage());

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}



















