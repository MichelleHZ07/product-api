package com.example.productservice.exception;

public class InsufficientQuantityException extends RuntimeException{
    public InsufficientQuantityException(Long id){
        super("Insufficient inventory for product " + id);
    }
}
