package com.paymentmethod.Services;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.paymentmethod.DAO.TransactionDAO;
import com.paymentmethod.Entity.User;
import com.paymentmethod.ExceptionHandling.InvalidAmountException;
import com.paymentmethod.model.Payment;

public class TransactionService {
    private TransactionDAO pDao;
    public TransactionService(){
        this.pDao=new TransactionDAO();
    }
    public void addPayment(Payment p,User u){
       try {
            p.validate();
            pDao.addPayment(p, u);
            if(p.pay(p.getAmount())){
                 pDao.UpdatePaymentSUCCES(p, u);
            }
            else{
                pDao.UpdatePaymentFAIL(p, u);
            }
       }catch(InvalidAmountException e){
            System.out.println(e);
       }catch(SQLException e){
            System.out.println(e);
       }    
    }

    public List<Payment> getAllPayment(User u){
        return pDao.getAllPayment(u);
    }
}
