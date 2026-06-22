package com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions;

public class InvalidIdException extends RuntimeException {
	private String message;

	public InvalidIdException(String message) {
		super(message);
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
}
