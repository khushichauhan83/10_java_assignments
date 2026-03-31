package com.mycompany.ass3.que3;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import java.sql.*;
import java.util.*;
import javax.sql.DataSource;

@Stateless
public class ProductBean {

@Resource(name="jdbc/ass3_10")
private DataSource ds;

public void addProduct(String name,double price,int stock,int cid) throws Exception{

Connection con=ds.getConnection();

PreparedStatement ps=con.prepareStatement(
"INSERT INTO ProductMaster(product_name,price,stock,category_id) VALUES(?,?,?,?)");

ps.setString(1,name);
ps.setDouble(2,price);
ps.setInt(3,stock);
ps.setInt(4,cid);

ps.executeUpdate();

ps.close();
con.close();
}

public List<Product> getAllProducts() throws Exception {

    List<Product> list = new ArrayList<>();

    Connection con = ds.getConnection();

    PreparedStatement ps = con.prepareStatement(
    "SELECT * FROM ProductMaster");

    ResultSet rs = ps.executeQuery();

    while(rs.next()){

        list.add(new Product(
            rs.getInt("product_id"),
            rs.getString("product_name"),
            rs.getDouble("price"),
            rs.getInt("stock"),
            rs.getInt("category_id")
        ));
    }

    rs.close();
    ps.close();
    con.close();

    return list;
}



// DELETE PRODUCT
public void deleteProduct(int id) throws Exception {

    Connection con = ds.getConnection();

    PreparedStatement ps = con.prepareStatement(
    "DELETE FROM ProductMaster WHERE product_id=?");

    ps.setInt(1, id);

    ps.executeUpdate();

    ps.close();
    con.close();
}



// UPDATE PRODUCT
public void updateProduct(int id,String name,double price,int stock,int cid) throws Exception{

    Connection con = ds.getConnection();

    PreparedStatement ps = con.prepareStatement(
    "UPDATE ProductMaster SET product_name=?,price=?,stock=?,category_id=? WHERE product_id=?");

    ps.setString(1,name);
    ps.setDouble(2,price);
    ps.setInt(3,stock);
    ps.setInt(4,cid);
    ps.setInt(5,id);

    ps.executeUpdate();

    ps.close();
    con.close();
}

}