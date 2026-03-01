package com.paymentmethod.ExceptionHandling;

public class ValidationException extends Exception{
    public ValidationException(String message){
        super(message);
    }
}
