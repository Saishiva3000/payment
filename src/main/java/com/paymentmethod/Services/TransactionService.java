package com.paymentmethod.Services;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.paymentmethod.DAO.TransactionDAO;
import com.paymentmethod.Entity.User;
import com.paymentmethod.ExceptionHandling.InvalidAmountException;
import com.paymentmethod.ExceptionHandling.RefundException;
import com.paymentmethod.ExceptionHandling.TransactionException;
import com.paymentmethod.gateway.Gateway;
import com.paymentmethod.model.PAYMENT_STATUS;
import com.paymentmethod.model.Payment;
import com.paymentmethod.utils.IdGenerator;
import com.paymentmethod.gateway.*;;

public class TransactionService {
    private TransactionDAO pDao;
    public TransactionService(){
        this.pDao=new TransactionDAO();
    }
    public void doPayment(Payment p,User u)throws TransactionException{
       try {
            p.validate();
            try{
                int id=pDao.addPayment(p, u);
                p.setTransactionID(IdGenerator.TransactionIdGenerator(id));
            }catch(SQLException e){
                // throw new TransactionException("Datebase problem",e);
            }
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

    public void doRefund(double amount,String TransactionID, User u)throws InvalidAmountException, TransactionException{
        try{
            Payment p = pDao.getPayment(TransactionID);
            if(p==null){
                throw new TransactionException("Transaction not found", TransactionID, null);
            }
            if(amount ==0){
                throw new InvalidAmountException("invalid amount for refund");
            }
            if(amount>p.getAmount()){
                throw new RefundException("you are expecting more amount than refund",TransactionID);
            }
            if(p.getStatus()!=PAYMENT_STATUS.SUCCESFUL){
                throw new RefundException("Transaction is not succesful", TransactionID);
            }
            pDao.addRefund(p, u);
            if(Gateway.refundGateway(amount)){
                 pDao.UpdateRefund(PAYMENT_STATUS.REFUND_SUCCESFUL,p,u);
            }
            pDao.UpdateRefund(PAYMENT_STATUS.REFUND_FAILED, p, u);
        }catch(SQLException e){
            //throw new TransactionException("Datebase Exception :" ,e);
        }
    }

    public List<Payment> getAllPayment(User u){
        List<Payment> item = new ArrayList<>();
        try{
        item = pDao.getAllPayment(u);
        }catch(SQLException e){
            //
        }
        return item;
    }
}
