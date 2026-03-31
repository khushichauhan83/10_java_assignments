/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.ass2;

import com.mycompany.ass2.Dbconn;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author root
 */
@WebServlet(name = "Registration", urlPatterns = {"/Registration"})
public class Registration extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Registration</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Registration at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      
      // 1️⃣ CAPTCHA VALIDATION
    String sessionCaptcha = (String) request.getSession().getAttribute("Chaptcha");
    String userCaptcha = request.getParameter("user_captcha");

    if (sessionCaptcha == null || userCaptcha == null ||
        !sessionCaptcha.equalsIgnoreCase(userCaptcha.trim())) {

        request.setAttribute("captchaError", "Captcha is invalid. Please try again.");
        request.getRequestDispatcher("registration.jsp").forward(request, response);
        return;
    }

    try {
        // 2️⃣ GET FORM DATA
        String username = request.getParameter("username");
        String loginId = request.getParameter("login_id");
        String password = request.getParameter("password");
        String question = request.getParameter("password_question");
        String answer = request.getParameter("password_answer");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String country = request.getParameter("country");
        String pin = request.getParameter("pin");
        String dob = request.getParameter("dob");

        // 3️⃣ DATABASE INSERT
        Connection con = Dbconn.getConnection();
        String sql = "INSERT INTO user_master(username, login_id, password, password_question, password_answer, email, phone, address, city, state, country, pin, dob) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, loginId);
        ps.setString(3, password);
        ps.setString(4, question);
        ps.setString(5, answer);
        ps.setString(6, email);
        ps.setString(7, phone);
        ps.setString(8, address);
        ps.setString(9, city);
        ps.setString(10, state);
        ps.setString(11, country);
        ps.setString(12, pin);
        ps.setString(13, dob);

        int i = ps.executeUpdate();
        con.close();

        if (i > 0) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("captchaError", "Registration failed. Try again.");
            request.getRequestDispatcher("registration.jsp").forward(request, response);
        }

    } catch (Exception e) {
        e.printStackTrace();
        request.setAttribute("captchaError", "Server error occurred.");
        request.getRequestDispatcher("registration.jsp").forward(request, response);
    }
    
        
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
