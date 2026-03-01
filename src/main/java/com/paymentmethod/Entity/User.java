package com.paymentmethod.Entity;

import com.paymentmethod.utils.IdGenerator;

public class User {
    private String UserID;
    private String UserName;
    private String email;

    public User(){}
    public User(String UserName,String email){
        this.UserName=UserName;
        this.email=email;
    }

    public String getUserName(){
        return this.UserName;
    }

    public String getEmail(){
        return this.email;
    }

    public void setUserID(String id){
        this.UserID=id;
    }

    public int getDBuserId(){
        return IdGenerator.UserDBIdGenerator(this.UserID);
    }
}
