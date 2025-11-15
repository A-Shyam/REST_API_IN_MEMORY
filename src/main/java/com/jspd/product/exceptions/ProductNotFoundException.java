package com.jspd.product.exceptions;

import org.springframework.web.bind.annotation.ControllerAdvice;


@ControllerAdvice


public class ProductNotFoundException extends RuntimeException{

	public ProductNotFoundException(String message) {
        // Calls the constructor of the parent class (RuntimeException)
        // to properly set the error message.
        super(message);
    }
    
    // Optional: No-argument constructor
    public ProductNotFoundException() {
        super();
    }
	
	public String getMessage() {
		// TODO Auto-generated method stub
		return "No product";
	}

}
