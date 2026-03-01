package com.paymentmethod.Entity;

public class User {
    private int DBuserid;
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

    public void setDBuserID(int id){
        this.DBuserid=id;
    }
    public int getDBuserId(){
        return this.DBuserid;
    }
}
