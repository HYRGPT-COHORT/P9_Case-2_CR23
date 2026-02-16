package com.its.user.exception;

public class UserIdInvalidException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UserIdInvalidException(String message) {
		super(message);
	}

}
