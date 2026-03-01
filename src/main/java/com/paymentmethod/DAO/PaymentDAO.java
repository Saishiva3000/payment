package com.paymentmethod.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.paymentmethod.Entity.User;
import com.paymentmethod.Entity.payment;
import com.paymentmethod.utils.DBConnection;

public class PaymentDAO {
    public int[] addUPI(payment p , User u) throws Exception{
        int [] id=new int[3];
        try(Connection con = DBConnection.getConnection()){
            try{
                con.setAutoCommit(false);
                String sql ="insert into upi (upi_id , user_id) values(?,?)";
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
                ps.setString(1,p.getUpiID());
                ps.setInt(2,u.getDBuserId());
                int rows = ps.executeUpdate();
                if(rows ==0){
                    throw new Exception("cannot create ppp");
                }
                try(ResultSet rs = ps.getGeneratedKeys()){
                    id[0]=rs.getInt(1);
                }catch (Exception e){
                    System.out.println(e);
                }
                String sql1 ="insert into card (card_no , user_id , expiryDate , cvv) values(?,?,?,?)";
                PreparedStatement ps1 = con.prepareStatement(sql1,Statement.RETURN_GENERATED_KEYS);
                ps1.setString(1,p.getCardNumber());
                ps1.setInt(2,u.getDBuserId());
                ps1.setDate(3, p.getExpriryDate());
                ps1.setString(4, p.getCvv());
                int rows1 = ps1.executeUpdate();
                if(rows1 ==0){
                    throw new Exception("cannot create ppp");
                }
                try(ResultSet rs = ps1.getGeneratedKeys()){
                    id[1]=rs.getInt(1);
                }catch (Exception e){
                    System.out.println(e);
                }
             String sql2 ="insert into wallets(wallet_id, user_id , wallet_provider) values(?,?,?)";
                PreparedStatement ps2 = con.prepareStatement(sql2,Statement.RETURN_GENERATED_KEYS);
                ps2.setString(1,p.getWalletID());
                ps2.setInt(2,u.getDBuserId());
                ps2.setString(3, p.getWalletprovider());
                //ps2.setString(4, p.getCvv());
                int rows2 = ps2.executeUpdate();
                if(rows2 ==0){
                    throw new Exception("cannot create ppp");
                }
                try(ResultSet rs = ps2.getGeneratedKeys()){
                    id[2]=rs.getInt(1);
                }catch (Exception e){
                    System.out.println(e);
                }
                con.setAutoCommit(true);
            }catch(SQLException e){
                con.rollback();
                System.out.println(e);
            }
        }catch(SQLException e){
            System.out.println(e);
        }
        return id;
    }
}
