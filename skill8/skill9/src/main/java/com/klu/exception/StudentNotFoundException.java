package com.klu.exception;

public class StudentNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 6202515928333981124L;

	public StudentNotFoundException(String message) {
        super(message);
    }
}