package com.aspire.inventorymanagement.exceptions;

public class ProductNotFoundException extends RuntimeException {
	
	public ProductNotFoundException(String message) {
		super(message);
	}
	public ProductNotFoundException(String message, Throwable causes) {
		super(message, causes);
	}

}
