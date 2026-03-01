package com.paymentmethod.model;

public interface Paymentmethod {
    public void validate() throws Exception;
    public boolean pay(double amount);
    public boolean refund(double amount);
}
