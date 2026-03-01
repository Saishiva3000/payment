package com.paymentmethod;

import java.util.Scanner;
import com.paymentmethod.Entity.*;
import com.paymentmethod.Services.*;

public class Main {
    public static void main(String[] args) {
        int choice;
        UserService US=new UserService();
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("1.create USER");
            System.out.println("Login");
            System.out.println("enter choice");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("enter name");
                    String name = sc.next();
                    System.out.println("Enter email");
                    String email=sc.next();
                    User user = new User(name, email);
                    String i=US.addUser(user);
                    user.setUserID(i);
                    payment p = new payment(i, email, null, i);
                    System.out.println("User CREATED with USER ID" + i);
            }
        }while(choice!=0);
    }
}
