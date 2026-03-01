package com.paymentmethod.model;

import com.paymentmethod.ExceptionHandling.ValidationException;
import com.paymentmethod.gateway.Gateway;
import com.paymentmethod.utils.Validate;

public class Walletpayment extends Payment{
    private String wallet_id;
    private String walletprovider;

    Walletpayment(double amount,String wallet_id,String Wallet_provider){
        super(amount, Wallet_provider);
        this.wallet_id=wallet_id;
    }

    @Override
    public void validate(){
        try{
            Validate.isValid(wallet_id, walletprovider);
        }catch(ValidationException e){
            e.getMessage();
        }
    }

    @Override
    public boolean pay(double pay){
        return Gateway.Walletgateway(pay);
    }

    @Override
    public boolean refund(double pay){
        return Gateway.Walletgateway(pay);
    }
}
