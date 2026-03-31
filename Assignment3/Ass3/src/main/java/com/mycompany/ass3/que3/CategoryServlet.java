/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.ass3.que3;

import jakarta.ejb.EJB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet(name = "CategoryServlet", urlPatterns = {"/CategoryServlet"})
public class CategoryServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CategoryServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CategoryServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @EJB
    CategoryBean bean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            List<Category> list = bean.getAllCategories();

            request.setAttribute("categoryList", list);

            request.getRequestDispatcher("que3_jsp/viewCategory.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

         String action = request.getParameter("action");

    try {

        // ADD CATEGORY
        if (action != null && action.equals("add")) {

            String name = request.getParameter("category_name");

            bean.addCategory(name);
        }

        // DELETE CATEGORY
        if (action != null && action.equals("delete")) {

            int id = Integer.parseInt(request.getParameter("id"));

            bean.deleteCategory(id);
        }

        // UPDATE CATEGORY
        if (action != null && action.equals("update")) {

            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("category_name");

            bean.updateCategory(id, name);
        }

        // Redirect to refresh category list
        response.sendRedirect(request.getContextPath() + "/CategoryServlet");

    } catch (Exception e) {
        e.printStackTrace();
    }
        
        
        
        
        
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}