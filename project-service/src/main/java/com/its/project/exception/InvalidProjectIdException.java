package com.its.project.exception;

public class InvalidProjectIdException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidProjectIdException(String message) {
		super(message);
	}

}
