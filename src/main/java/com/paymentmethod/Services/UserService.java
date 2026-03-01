package com.paymentmethod.Services;

import java.sql.SQLException;

import com.paymentmethod.DAO.UserDAO;
import com.paymentmethod.Entity.User;
import com.paymentmethod.ExceptionHandling.*;
import com.paymentmethod.utils.*;


public class UserService {
    private UserDAO uDao;
    public UserService(){
        uDao=new UserDAO();
    }
    
    public String addUser(User u){
        String s="";
        try{
            int id = uDao.addUser(u);
            if(id==0){
                throw new UserNotFoundException("User not created");
            }
            else{
                u.setDBuserID(id);
                s= IdGenerator.UserID(id);
            }
        }catch(SQLException | UserNotFoundException e){
            e.getMessage();
        }
        return s;   
    }
} 
