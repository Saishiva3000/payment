package com.paymentmethod.utils;

import java.sql.*;

public class DBConnection {
    private static final String url ="jdbc:mysql://localhost:3306/mysql";
    private static final String user="root";
    private static final String pass="_Shiva123@";
    public static Connection getConnection() throws SQLException{
        try{
             return DriverManager.getConnection(url,user,pass);
        }catch(SQLException e){
            throw new SQLException("connection panicheyaledhu");
        }
    }
}
