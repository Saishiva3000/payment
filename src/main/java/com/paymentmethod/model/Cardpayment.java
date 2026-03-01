package com.paymentmethod.model;

import java.time.LocalDate;

import com.paymentmethod.ExceptionHandling.ValidationException;
import com.paymentmethod.gateway.Gateway;
import com.paymentmethod.utils.Validate;

public class Cardpayment extends Payment{
    private String CardNo;
    private LocalDate ExpiryDate;
    private String cvv;

    public Cardpayment(String CardNo,LocalDate ExpiryDate , String cvv,double amount){
        super(amount,"CARD");
        this.CardNo=CardNo;
        this.ExpiryDate=ExpiryDate;
        this.cvv=cvv;
    }

    @Override
    public void validate(){
        try{
            Validate.isValid(CardNo, ExpiryDate, cvv);
        }catch(ValidationException e){
            e.getMessage();
        }
    }
    
    @Override
    public boolean pay(double amount){
        return Gateway.Cardgateway(amount);
    }

    @Override
    public boolean refund(double amount){
        return Gateway.Cardgateway(amount);
    }
}
