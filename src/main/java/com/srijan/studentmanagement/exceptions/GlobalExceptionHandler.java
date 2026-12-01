package com.srijan.studentmanagement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleStudentNotFound(
	        StudentNotFoundException ex) {

	    ErrorResponse errorResponse = new ErrorResponse(
	        404,
	        "Not Found",
	        ex.getMessage()
	    );

	    return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                         .body(errorResponse);
	}
}
