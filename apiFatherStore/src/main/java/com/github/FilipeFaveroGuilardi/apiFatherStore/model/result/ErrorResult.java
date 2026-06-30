package com.github.FilipeFaveroGuilardi.apiFatherStore.model.result;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor

public class ErrorResult {
	private String errorOutput;
	private Instant timestamp;
	private HttpStatus httpStatus;
	private Set<String> errors = new HashSet<>();

	public ErrorResult(String errorOutput, Instant timestamp, HttpStatus httpStatus) {
		this.errorOutput = errorOutput;
		this.timestamp = timestamp;
		this.httpStatus = httpStatus;
	}


	public ErrorResult(Set<String> errors) {
		this.errors = errors;
	}

	public void addErrorToErrors(String errorToAdd) {
		errors.add(errorToAdd);
	}
}
