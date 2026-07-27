package com.aspire.inventorymanagement.exceptions;



public class SellerNotFoundException extends RuntimeException {
	public SellerNotFoundException(String message) {
		super(message);
	}
	public SellerNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}

}
