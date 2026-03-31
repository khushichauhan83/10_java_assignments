/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_ass1_5;

import com.sun.jdi.connect.spi.Connection;
import java.sql.DriverManager;

/**
 *
 * @author root
 */
public class Dbcon {
    
    public static java.sql.Connection getConnection() {
        java.sql.Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ass1_5_10",
                "root",
                "root"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
   
}
