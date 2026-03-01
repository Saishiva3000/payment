package com.paymentmethod.ExceptionHandling;

public class UserNotFoundException extends Exception{
    public UserNotFoundException(String s){
        super(s);
    }
}
