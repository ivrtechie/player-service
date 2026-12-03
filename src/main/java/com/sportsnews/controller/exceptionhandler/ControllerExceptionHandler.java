package com.sportsnews.controller.exceptionhandler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sportsnews.model.ArcApiResponse;

@RestControllerAdvice
public class ControllerExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ArcApiResponse<Object>> handleNotFound(ResourceNotFoundException ex) {

		ArcApiResponse<Object> response = new ArcApiResponse<>(
				false,
				404,
				ex.getMessage(),
				"",
				LocalDateTime.now()
				);
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(response);
	}
	
	@ExceptionHandler(NoContentException.class)
	public ResponseEntity<ArcApiResponse<Object>> handleNoContentFound(NoContentException ex) {


		ArcApiResponse<Object> response = new ArcApiResponse<>(
				false,
				404,
				ex.getMessage(),
				"",
				LocalDateTime.now()
				);
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.body(response);
	}	
	
	@ExceptionHandler(InvalidDataException.class)
	public ResponseEntity<ArcApiResponse<Object>> handleInvalidData(InvalidDataException ex) {

		//System.out.println(ex.getLocalizedMessage());
		ArcApiResponse<Object> response = new ArcApiResponse<>(false,
				400,
				ex.getLocalizedMessage(),
				"",
				LocalDateTime.now());
	
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(response);
	}	


}
