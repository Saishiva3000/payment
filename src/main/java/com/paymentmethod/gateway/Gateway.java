package com.paymentmethod.gateway;

public class Gateway {
    public static boolean Upigateway(){
        System.out.println("calling UPI gate way");
        return true;
    }

    public static boolean Cardgateway(){
        System.out.println("calling card gate way");
        return true;
    }

    public static boolean Walletgateway(){
        System.out.println("calling wallet gate way");
        return true;
    }
}
