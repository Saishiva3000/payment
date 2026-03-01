package com.paymentmethod.model;

import com.paymentmethod.ExceptionHandling.*;
import java.sql.*;
import java.time.LocalDateTime;
import com.paymentmethod.model.PAYMENT_STATUS;
import com.paymentmethod.utils.DateTime;
import com.paymentmethod.utils.IdGenerator;
import com.paymentmethod.ExceptionHandling.*;

public abstract class Payment implements Paymentmethod{
    private String TransactionID;
    private double amount;
    private PAYMENT_STATUS Status;
    private String PaymentType;
    private Timestamp Createdtime;
    private Timestamp Processedtime;

    public Payment(double amount , String PaymentType){
        this.amount=amount;
        this.PaymentType=PaymentType;
        this.Createdtime=Timestamp.valueOf(LocalDateTime.now());
        this.Status=PAYMENT_STATUS.PENDING;
    }

    public Payment(String PaymentID , double amount , PAYMENT_STATUS status , String PaymentType , Timestamp Createdtime , Timestamp Processedtime){
        this.TransactionID=PaymentID;
        this.amount=amount;
        this.Status=status;
        this.PaymentType=PaymentType;
        this.Createdtime=Createdtime;
        this.Processedtime=Processedtime;
    }

    public void validate()throws InvalidAmountException{
        if(amount<0){
            throw new InvalidAmountException("invalid amount");
        }
    }

    public double getAmount(){
        return this.amount;
    }

    public PAYMENT_STATUS getStatus(){
        return this.Status;
    }

    public String getType(){
        return this.PaymentType;
    }

    public boolean setStatusCompleted(){
        if(this.Status==PAYMENT_STATUS.PENDING){
            this.Status=PAYMENT_STATUS.SUCCESFUL;
            return true;
        }
        return false;
    }

    public Timestamp getCreatedTime(){
        return this.Createdtime;
    }

    public Timestamp getprocessedTime(){
        return DateTime.dateTimestamp();
    }

    public void setTransactionID(String s){
        this.TransactionID=s;
    }

    public String getTransactionID(){
        return this.TransactionID;
    }

    public int getTransactionDbId(){
        return IdGenerator.TransactionDbIdGenerator(this.TransactionID);
    }
}
