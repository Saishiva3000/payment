package com.paymentmethod.Entity;

import java.security.Timestamp;
import java.sql.Date;
import java.time.LocalDate;

public class payment{
    private String paymentID;
    private String upi_id;
    private int upi_method_id;
    private String card_number;
    private Date expiry;
    private String cvv;
    private int card_method_id;
    private String wallet_id;
    private String wallet_provider;
    private int wallet_method_id;
    
    public payment(String upi_id,String card_number,Date expiry , String wallet_id){
        this.upi_id=upi_id;
        this.card_number=card_number;
        this.expiry=expiry;
        this.wallet_id=wallet_id;
    }

    public String getPaymentID(){
        return this.paymentID;
    }
    
    public String getUpiID(){
        return this.upi_id;
    }

    public String getCardNumber(){
        return this.card_number;
    }

    public Date getExpriryDate(){
        return this.expiry;
    }
    
    public String getCvv(){
        return this.cvv;
    }

    public String getWalletID(){
        return this.wallet_id;
    }

    public void setPaymentID(String s){
        this.paymentID=s;
    }

    public void setUpi_method_id(int id){
        this.upi_method_id=id;
    }

    public void setCard_method_id(int id){
        this.card_method_id=id;
    }

    public void setWallet_method_id(int id){
        this.wallet_method_id=id;
    }

    public int getUpi_method_id(){
        return this.upi_method_id;
    }

    public int getCard_method_id(){
        return this.card_method_id;
    }
    
    public int getWallet_method_id(){
        return this.wallet_method_id;
    }

    public String getWalletprovider(){
        return this.wallet_provider; 
    }
}
