package com.paymentmethod.Services;

import com.paymentmethod.DAO.PaymentDAO;
import com.paymentmethod.Entity.User;
import com.paymentmethod.Entity.payment;
import com.paymentmethod.utils.IdGenerator;

public class Paymentservice {
    private PaymentDAO pDao;
    public Paymentservice(){
        this.pDao=new PaymentDAO();   
    }
    
    public void addUPI(payment p, User u){
       try {
        int[] id = new int[3];
        id= pDao.addUPI(p,u);
        p.setUpi_method_id(id[0]);
        p.setCard_method_id(id[1]);
        p.setWallet_method_id(id[2]);
       } catch (Exception e) {
        // TODO: handle exception
       }
    }
}
