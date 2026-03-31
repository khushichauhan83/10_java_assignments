package com.mycompany.ass2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/AddProduct")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 50
)
public class AddProduct extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> categories = new ArrayList<>();

        try (Connection con = Dbconn.getConnection();
             PreparedStatement ps =
                 con.prepareStatement("SELECT category_id, category_name FROM category_master");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("category_id"));
                c.setName(rs.getString("category_name"));
                categories.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("categories", categories);
        request.getRequestDispatcher("addproduct.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String name = request.getParameter("name");
            String unit = request.getParameter("unit");

            double price = Double.parseDouble(request.getParameter("price"));

            // ✅ SAFE discount
            double discount = 0;
            String d = request.getParameter("discount");
            if (d != null && !d.isEmpty()) {
                discount = Double.parseDouble(d);
            }

            // ✅ SAFE stock
            int stock = 0;
            String s = request.getParameter("stock");
            if (s != null && !s.isEmpty()) {
                stock = Integer.parseInt(s);
            }

            // ✅ SAFE category
            String cId = request.getParameter("category_id");
            if (cId == null || cId.isEmpty()) {
                throw new RuntimeException("Category not selected");
            }
            int categoryId = Integer.parseInt(cId);

            // IMAGE
            Part imagePart = request.getPart("image");
            if (imagePart == null || imagePart.getSize() == 0) {
                throw new RuntimeException("Image not selected");
            }

            String fileName = System.currentTimeMillis() + "_" +
                    imagePart.getSubmittedFileName();

            // ✅ CORRECT PATH (DEPLOYED APP)
            String uploadPath = getServletContext().getRealPath("/images");
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            Files.copy(
                imagePart.getInputStream(),
                new File(uploadDir, fileName).toPath(),
                StandardCopyOption.REPLACE_EXISTING
            );

            // DB INSERT
            try (Connection con = Dbconn.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO product_master " +
                     "(product_name, price, unit, discount, image, category_id, stock) " +
                     "VALUES (?,?,?,?,?,?,?)")) {

                ps.setString(1, name);
                ps.setDouble(2, price);
                ps.setString(3, unit);
                ps.setDouble(4, discount);
                ps.setString(5, fileName);
                ps.setInt(6, categoryId);
                ps.setInt(7, stock);

                ps.executeUpdate();
            }

            response.sendRedirect("AdminProductList");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("addproduct.jsp").forward(request, response);
        }
    }
}
