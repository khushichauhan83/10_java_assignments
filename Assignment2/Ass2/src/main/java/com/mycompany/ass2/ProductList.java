package com.mycompany.ass2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/ProductList")
public class ProductList extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<Product> products = new ArrayList<>();
        try (Connection con = Dbconn.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM product_master");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("product_id"));
                p.setName(rs.getString("product_name"));
                p.setPrice(rs.getDouble("price"));
                p.setDiscount(rs.getDouble("discount"));
                p.setUnit(rs.getString("unit"));
                p.setStock(rs.getInt("stock"));
                p.setImage(rs.getString("image"));
                p.setCategoryId(rs.getInt("category_id"));
                products.add(p);
            }

        } catch (Exception e) { e.printStackTrace(); }

        request.setAttribute("products", products);
        try { request.getRequestDispatcher("productlist.jsp").forward(request, response); } catch (Exception e) { e.printStackTrace(); }
    }
}
