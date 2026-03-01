package com.paymentmethod.DAO;

import java.sql.*;
import com.paymentmethod.*;
import com.paymentmethod.Entity.User;
import com.paymentmethod.utils.DBConnection;

public class UserDAO {
     public int addUser(User u) throws SQLException{
        int id =0;
        try(Connection con = DBConnection.getConnection()){
            String sql="insert into user(user_name , user_email) values(?,?)";
            PreparedStatement ps = con.prepareStatement(sql , Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, u.getUserName());
            ps.setString(2,u.getEmail());
            int rowsAffected = ps.executeUpdate();
            if(rowsAffected==0){
                throw new SQLException("user addition atu itu ayindi bhaya");
            }
            try(ResultSet rs = ps.getGeneratedKeys()){
                if(rs.next()){
                    id = rs.getInt(1);
                }
                else{
                    throw new SQLException("user not found id extraction failed");
                }
            }
            con.close();
        }catch(SQLException e){
            e.getMessage();
        }
        return id;
     }
}
