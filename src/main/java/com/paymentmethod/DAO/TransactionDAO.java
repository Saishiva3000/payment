package com.paymentmethod.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.paymentmethod.Entity.User;
import com.paymentmethod.ExceptionHandling.TransactionException;
import com.paymentmethod.ExceptionHandling.UserNotFoundException;
import com.paymentmethod.model.PAYMENT_STATUS;
import com.paymentmethod.model.Payment;
import com.paymentmethod.model.UPIpayment;
import com.paymentmethod.utils.DBConnection;
import com.paymentmethod.utils.IdGenerator;


public class TransactionDAO {
    public int addPayment(Payment p,User u)throws SQLException , TransactionException{
        int id=0;
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Insert into Transaction (amount , status , type , createdTime,user_id) values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            ps.setDouble(1,p.getAmount());
            ps.setString(2,PAYMENT_STATUS.PENDING.toString());
            ps.setString(3,p.getType());
            ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(5, u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                throw new SQLException("payment  failed");
            }
            try(ResultSet rs = ps.getGeneratedKeys()){
                id = rs.getInt(1);
                if(id==0){
                    con.rollback();
                    //throw new TransactionException("failed to get Transaction",e);
                    throw new SQLException("cannot get id");
                }
            } catch (SQLException e) {
                con.rollback();
                throw new SQLException("DB getting generated key failed");
            }
            con.commit();
            } catch (Exception e) {
                 con.rollback();
                 throw new SQLException("insert failed");
            }
        }catch(SQLException e){          
            e.printStackTrace();
            throw new SQLException("DB Connection Failed");
        }
        return id;
    }

    public void UpdatePaymentSUCCES(Payment p , User u)throws SQLException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Update Transaction set status =? , processedTime = ? where Transaction_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            //ps.setDouble(1,p.getAmount());
            ps.setString(1,PAYMENT_STATUS.SUCCESFUL.toString());
            ps.setTimestamp(2,p.getprocessedTime());
           // ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(3,u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                con.rollback();
                throw new SQLException("payment record failed but credited from your account and will be refunded");
            }
            con.commit();
            }catch (Exception e){
                con.rollback();
                throw new SQLException("");                
            }
        }catch(SQLException e){          
            e.printStackTrace();
            throw new SQLException("DB Connection Failed");
        }
    }

     public void UpdatePaymentFAIL(Payment p , User u)throws SQLException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Update Transaction set status =? , processedTime = ? where Transaction_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            //ps.setDouble(1,p.getAmount());
            ps.setString(1,PAYMENT_STATUS.FAILED.toString());
            ps.setTimestamp(2,p.getprocessedTime());
           // ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(3,u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                con.rollback();
                throw new SQLException("payment  failed , MONEY NOT DEBITED");
            }
            con.commit();
            } catch (Exception e) {
                 con.rollback();
                 throw new SQLException("");
            }
        }catch(SQLException e){          
            e.printStackTrace();
            throw new SQLException("DB Connection failed");
        }
    }

   public void addRefund(Payment p,User u)throws SQLException , TransactionException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Insert into Transaction (amount , status , type , createdTime,user_id) values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1,p.getAmount());
            ps.setString(2,PAYMENT_STATUS.REFUND_PENDING.toString());
            ps.setString(3,p.getType());
            ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(5, u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                throw new SQLException("refund failed");
            }
            con.commit();
            } catch (Exception e) {
                 con.rollback();
                 throw new SQLException("insert failed");
            }
        }catch(SQLException e){          
            e.printStackTrace();
            throw new SQLException("DB Connection Failed");
        }
    }

    public void UpdateRefund(PAYMENT_STATUS pse,Payment p , User u)throws SQLException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Update Transaction set status =? , processedTime = ? where Transaction_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            //ps.setDouble(1,p.getAmount());
            ps.setString(1,pse.toString());
            ps.setTimestamp(2,p.getprocessedTime());
           // ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(3,u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                con.rollback();
                throw new SQLException("payment record failed but credited from your account and will be refunded");
            }
            con.commit();
            }catch (Exception e){
                con.rollback();
                throw new SQLException("");                
            }
        }catch(SQLException e){          
            e.printStackTrace(); 
            throw new SQLException("DB Connection Failed");
        }
    }

    public Payment getPayment(String id)throws SQLException{
        Payment p = null;
        try(Connection con = DBConnection.getConnection()){
            String sql = "Select * from Transaction where Transaction_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, IdGenerator.TransactionDbIdGenerator(id));
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                p = new UPIpayment(id,rs.getDouble("amount"),PAYMENT_STATUS.reverse(rs.getString("status")),rs.getString("type"),rs.getTimestamp("createdTime"),rs.getTimestamp("processedTime"));
            }
            else{
                throw new SQLException("NO payment like that");
            }
        } catch (SQLException e) {
            throw new SQLException("eee");
        }
        return p;
    }

    public List<Payment> getAllPayment(User u) throws SQLException{
        List<Payment> item = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()){
            String sql = "select * from Transaction where user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, u.getDBuserId());
            ResultSet rs = ps.executeQuery();
                while(rs.next()){
                    Payment p = new UPIpayment(rs.getString("Payment_id") , rs.getDouble("amount"),PAYMENT_STATUS.reverse(rs.getString("status")),rs.getString("type"),rs.getTimestamp("createdTime"),rs.getTimestamp("processedTime"));
                    item.add(p);
                }

        } catch (SQLException e) {
            System.out.println(e);
            throw new SQLException("");
        }
        return item;
    }

}
