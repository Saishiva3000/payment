package com.paymentmethod.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.paymentmethod.Entity.User;
import com.paymentmethod.ExceptionHandling.UserNotFoundException;
import com.paymentmethod.model.PAYMENT_STATUS;
import com.paymentmethod.model.Payment;
import com.paymentmethod.model.UPIpayment;
import com.paymentmethod.utils.DBConnection;


public class TransactionDAO {
    public void addPayment(Payment p,User u)throws SQLException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Insert into Transaction (amount , status , type , createdTime,user_id) values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1,p.getAmount());
            ps.setString(2,PAYMENT_STATUS.PENDING.toString());
            ps.setString(3,p.getType());
            ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(5, u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                throw new SQLException("payment  failed");
            }
            con.commit();
            } catch (Exception e) {
                // TODO: handle exception
                 con.rollback();
            }
        }catch(SQLException e){          
            e.printStackTrace();
        }
    }

    public void UpdatePaymentSUCCES(Payment p , User u)throws SQLException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Update Transaction set status =? , processedTime = ? where payment_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            //ps.setDouble(1,p.getAmount());
            ps.setString(1,PAYMENT_STATUS.SUCCESFUL.toString());
            ps.setTimestamp(2,p.getprocessedTime());
           // ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(3,u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                throw new SQLException("payment record failed but credited from your account and will be refunded");
            }
            con.commit();
            } catch (Exception e) {
                // TODO: handle exception
                 con.rollback();
            }
        }catch(SQLException e){          
            e.printStackTrace();
        }
    }

     public void UpdatePaymentFAIL(Payment p , User u)throws SQLException{
        try(Connection con = DBConnection.getConnection()){
            try {
                con.setAutoCommit(false);
            String sql = "Update Transaction set status =? , processedTime = ? where payment_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            //ps.setDouble(1,p.getAmount());
            ps.setString(1,PAYMENT_STATUS.FAILED.toString());
            ps.setTimestamp(2,p.getprocessedTime());
           // ps.setTimestamp(4,p.getCreatedTime());
            ps.setInt(3,u.getDBuserId());
            int rows= ps.executeUpdate();
            if(rows==0){
                throw new SQLException("payment  failed , MONEY NOT DEBITED");
            }
            con.commit();
            } catch (Exception e) {
                 con.rollback();
            }
        }catch(SQLException e){          
            e.printStackTrace();
        }
    }

    public List<Payment> getAllPayment(User u){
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

        } catch (Exception e) {
            // TODO: handle exception
        }
        return item;
    }

}
