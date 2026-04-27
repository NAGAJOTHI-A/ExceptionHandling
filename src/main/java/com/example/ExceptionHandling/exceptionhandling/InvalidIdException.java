package com.example.ExceptionHandling.exceptionhandling;

public class InvalidIdException extends RuntimeException{

	public InvalidIdException(String message) {
		super(message);
	}
}
