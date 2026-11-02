package com.amit.rest.exception;

/**
 * ProductNotFoundException
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String msg) {
        super(msg);
    }
}
