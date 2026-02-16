package com.its.issue.exception;

public class InvalidIssueIdException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidIssueIdException(String message) {
		super(message);
	}

}
