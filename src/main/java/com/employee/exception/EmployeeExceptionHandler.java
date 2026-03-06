package com.employee.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeExceptionHandler {
	
	
	  public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
	        
	        Map<String, String> errors = new HashMap();
	        
	        ex.getBindingResult().getFieldErrors().forEach(error -> {
	            errors.put(error.getField(), error.getDefaultMessage());
	        });
	        
	        return errors; // Example: { "name": "must not be blank", "salary": "must be greater than zero" }
	    }
	
	
	

}
