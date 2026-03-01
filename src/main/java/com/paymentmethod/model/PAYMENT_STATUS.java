package com.paymentmethod.model;

public enum PAYMENT_STATUS {
    REFUND_STARTED,REFUND_SUCCESFUL,REFUND_PENDING,PENDING,SUCCESFUL,STARTED,FAILED;
     
    private static final PAYMENT_STATUS[] values = PAYMENT_STATUS.values();
    public static PAYMENT_STATUS reverse(String s){
        for(int i=0;i<values.length;i++){
            if(values[i].toString().equalsIgnoreCase(s)){
                return values[i];
            }
        }
        return null;
    }
}
