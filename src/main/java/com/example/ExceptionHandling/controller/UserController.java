package com.example.ExceptionHandling.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ExceptionHandling.exceptionhandling.InvalidIdException;
import com.example.ExceptionHandling.exceptionhandling.NotFoundException;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@GetMapping("/{id}")
	public String getUser(@PathVariable int id) 
	{
		if(id == 0){
			/* throw new RuntimeException(); */
			throw new NotFoundException("user not found");
		}
		else if(id<0) {
			throw new InvalidIdException("invalid id");
		}
		else {
			return "User found";
		}
	}
	
	/*
	 * @ExceptionHandler(NotFoundException.class) public ResponseEntity<String>
	 * handleNotFound(NotFoundException ex){ return new
	 * ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_FOUND); }
	 * 
	 * @ExceptionHandler(InvalidIdException.class) public ResponseEntity<String>
	 * handleInvalidId(InvalidIdException ex){ return new
	 * ResponseEntity<String>(ex.getMessage(), HttpStatus.BAD_REQUEST); }
	 */
}
