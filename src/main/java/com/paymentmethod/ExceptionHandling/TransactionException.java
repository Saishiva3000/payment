package com.paymentmethod.ExceptionHandling;

public class TransactionException extends Exception{
    private final String ErrorCode;
    public TransactionException(String s ,String e,Throwable cause){
        super(s);
        this.ErrorCode=e;
    }
    public String getErrorCode(){
        return this.ErrorCode;
    }
}
