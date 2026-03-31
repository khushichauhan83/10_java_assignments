/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ass2;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author root
 */
public class Dbconn {
    
    public static Connection getConnection() {

        Connection con = null;

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ass2_10",
                "root",
                "root"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
    
}
