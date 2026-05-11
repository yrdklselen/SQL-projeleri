/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vacationapp;

import java.sql.*;
public class DB {
    public static Connection connectDB(){
        try{
            Class.forName("org.sqlite.JDBC");
            String DbURL="jdbc:sqlite:vacation.db";
            Connection conn;
            conn=DriverManager.getConnection(DbURL);
            System.out.println("Connected");
            return conn;
        }
        catch(Exception e){
            System.out.println("Failed");
            return null;
        }
    }
}
