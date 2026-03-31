/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */

package java_ass1_4;

import java.sql.*;

public class Dbcon {
    
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ass1_4_10",
                "root",
                "root"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
    
}
