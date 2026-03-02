package it.diegotaioli.sanremo.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Object> handleResourceNotFound(ResourceNotFoundException ex) {
		
		Map<String, Object> body = new HashMap<String, Object>();
		body.put("status", HttpStatus.NOT_FOUND);
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<Object>(body,HttpStatus.NOT_FOUND);
	}
	

}
