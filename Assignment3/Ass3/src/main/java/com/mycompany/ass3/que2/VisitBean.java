/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ass3.que2;

import jakarta.ejb.Stateful;
import jakarta.annotation.Resource;
import javax.sql.DataSource;
import java.sql.*;

/**
 *
 * @author root
 */

@Stateful
public class VisitBean {
    
     private int visitCount = 0;

    @Resource(lookup = "jdbc/ass3_10")
    private DataSource ds;

    public int recordVisit(String ip) {

        visitCount++;  // Stateful behavior

        try (Connection con = ds.getConnection()) {

            // Check if IP exists
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT visit_count FROM page_visits WHERE ip_address = ?");
            ps1.setString(1, ip);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                // Update existing record
                int dbCount = rs.getInt("visit_count") + 1;

                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE page_visits SET visit_count = ? WHERE ip_address = ?");
                ps2.setInt(1, dbCount);
                ps2.setString(2, ip);
                ps2.executeUpdate();

                return dbCount;

            } else {
                // Insert new record
                PreparedStatement ps3 = con.prepareStatement(
                    "INSERT INTO page_visits(ip_address, visit_count) VALUES (?,1)");
                ps3.setString(1, ip);
                ps3.executeUpdate();

                return 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return visitCount;
    }
    
}
