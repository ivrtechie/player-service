package com.sportsnews.controller.exceptionhandler;

public class InvalidDataException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public InvalidDataException(String arg1) {
		super(arg1);
	}
}
