package com.paymentmethod.ExceptionHandling;

public class RefundException extends RuntimeException{
    private final String ErrorCode;
    public RefundException(String message,String e ,Throwable cause){
        super(message);
        this.ErrorCode=e;
    }
    public RefundException(String s,String e){
        super(s);
        this.ErrorCode=e;
    }
    public String ErrorCode(){
        return this.ErrorCode;
    }
}
