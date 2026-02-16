package com.its.issue.exception;

public class IssueNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public IssueNotFoundException(String message) {
		super(message);
	}

	public IssueNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}
}
