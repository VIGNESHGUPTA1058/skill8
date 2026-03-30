package com.klu.exception;

public class InvalidInputException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 6097923976602005133L;

	public InvalidInputException(String message) {
        super(message);
    }
}