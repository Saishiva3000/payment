package com.paymentmethod.utils;

public class IdGenerator {
    static int seq=0;
    public static String UserID(int id){
         return "USR" + DateTime.date() + id;
    }

    public static String UpiIdGenerrator(String name){
        name= name.replace(" ","");
        return name +"@"+"ybl";
    }

    public static int UserDBIdGenerator(String id){
        return Integer.parseInt(id.substring(10,id.length()));
    }

    public static String CardNoGenerator(){
        seq++;
        if(seq==999){
            seq=0;
        }
        return DateTime.datetime() + String.format("%03d",seq);
    }

    public static String WalletIdGenerator(){
       seq++;
        if(seq==999){
            seq=0;
        }
        return DateTime.datetime() + String.format("%03d",seq);
    }   
    
    public static String TransactionIdGenerator(int id){
        return "TXN" +DateTime.date()+id;
    }

    public static int TransactionDbIdGenerator(String id){
        return Integer.parseInt(id.substring(10,id.length()));
    }
}
