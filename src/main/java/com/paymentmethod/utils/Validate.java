package com.paymentmethod.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.paymentmethod.ExceptionHandling.ValidationException;

public class Validate {

    

    public static void isValid(String upi) throws ValidationException{
        final String UPI_ID_REGEX="^[\\w]+@ybl$";
        if(upi.matches(UPI_ID_REGEX)){
            throw new ValidationException("invalid Upi id");
        }
    }

    public static void isValid(String cNo,LocalDate Expiry,String cvv) throws ValidationException{
        final String CARD_NO_REGEX="^[1-9][0-9]{17}$";
        if(!cNo.matches(CARD_NO_REGEX)){
            throw new ValidationException("invalid card no");
        }
        if(LocalDate.now().compareTo(Expiry)>0){
            throw new ValidationException("card Expired");
        }
        if(cvv.length()!=3){
            throw new ValidationException("invalid cvv");
        }
    }

    public static void isValid(String id,String provider) throws ValidationException{
        final String WALLET_ID_REGEX="^[0-9]{17}$";
        final String WALLET_PROVIDER_REGEX="^(paytm | gpay | phonepe)$";
        if(!id.matches(WALLET_ID_REGEX)){
            throw new ValidationException("invalid id");
        }
        if(!provider.matches(WALLET_PROVIDER_REGEX)){
            throw new ValidationException("invalid provider");
        }
    }

}
