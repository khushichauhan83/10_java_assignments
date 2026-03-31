package com.mycompany.ass3.que3;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import java.sql.*;
import java.util.*;
import javax.sql.DataSource;

@Stateless
public class CategoryBean {

    @Resource(name="jdbc/ass3_10")
    private DataSource ds;

    // ADD CATEGORY
    public void addCategory(String name) throws Exception {

        Connection con = ds.getConnection();

        PreparedStatement ps = con.prepareStatement(
        "INSERT INTO CategoryMaster(category_name) VALUES(?)");

        ps.setString(1, name);
        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // GET ALL CATEGORIES
    public List<Category> getAllCategories() throws Exception {

        List<Category> list = new ArrayList<>();

        Connection con = ds.getConnection();

        PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM CategoryMaster");

        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            list.add(new Category(
                    rs.getInt("category_id"),
                    rs.getString("category_name")
            ));
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }

   // DELETE CATEGORY
public void deleteCategory(int id) throws Exception {

    Connection con = ds.getConnection();

    PreparedStatement ps = con.prepareStatement(
    "DELETE FROM CategoryMaster WHERE category_id=?");

    ps.setInt(1, id);

    ps.executeUpdate();

    ps.close();
    con.close();
}


// UPDATE CATEGORY
public void updateCategory(int id, String name) throws Exception {

    Connection con = ds.getConnection();

    PreparedStatement ps = con.prepareStatement(
    "UPDATE CategoryMaster SET category_name=? WHERE category_id=?");

    ps.setString(1, name);
    ps.setInt(2, id);

    ps.executeUpdate();

    ps.close();
    con.close();
}



}