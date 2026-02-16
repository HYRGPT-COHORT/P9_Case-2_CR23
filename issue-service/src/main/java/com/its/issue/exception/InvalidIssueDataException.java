package com.its.issue.exception;

public class InvalidIssueDataException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidIssueDataException(String message) {
		super(message);
	}

}
