package com.paymentmethod.gateway;

public class Gateway {
    public static boolean Upigateway(double amount){
        System.out.println("calling UPI gate way");
        return true;
    }

    public static boolean Cardgateway(double amount){
        System.out.println("calling card gate way");
        return true;
    }

    public static boolean Walletgateway(double amount){
        System.out.println("calling wallet gate way");
        return true;
    }

    public static boolean refundGateway(double amount){
        System.out.println("calling refund gate way");
        return true;
    }
}
