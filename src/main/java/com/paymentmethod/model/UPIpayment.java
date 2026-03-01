package com.paymentmethod.model;

import java.sql.Timestamp;

import com.paymentmethod.Entity.payment;
import com.paymentmethod.ExceptionHandling.ValidationException;
import com.paymentmethod.gateway.Gateway;
import com.paymentmethod.utils.*;

public class UPIpayment extends Payment{
    private String UPI_ID;
    UPIpayment(String id,double amount){
        super(amount , "UPI");
        this.UPI_ID=id;
    }
    
     public UPIpayment(String PaymentID , double amount , PAYMENT_STATUS status , String PaymentType , Timestamp Createdtime , Timestamp Processedtime){
        super(PaymentID,amount,status,PaymentType,Createdtime,Processedtime);
    }
    
    @Override
    public void validate(){
        try{
            Validate.isValid(UPI_ID);
        }catch(ValidationException e){
             System.out.println(e);
        }
    }
    
    @Override
    public boolean pay(double amount){
        return Gateway.Upigateway(amount);
    }
    @Override
    public boolean refund(double amount){
        return Gateway.Upigateway(amount);
    }

}
