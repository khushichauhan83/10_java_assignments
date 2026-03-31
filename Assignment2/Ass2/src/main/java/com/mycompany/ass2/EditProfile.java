/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.ass2;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author root
 */
@WebServlet(name = "EditProfile", urlPatterns = {"/EditProfile"})
public class EditProfile extends HttpServlet {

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
            out.println("<title>Servlet EditProfile</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet EditProfile at " + request.getContextPath() + "</h1>");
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
        
        HttpSession session = request.getSession(false);

    // Session check
    if (session == null || session.getAttribute("login_id") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String loginId = session.getAttribute("login_id").toString();

    try {
        Connection con = Dbconn.getConnection();

        String sql = "SELECT username, email, phone, address, city, state, country, pin, dob "
                   + "FROM user_master WHERE login_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, loginId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            request.setAttribute("username", rs.getString("username"));
            request.setAttribute("email", rs.getString("email"));
            request.setAttribute("phone", rs.getString("phone"));
            request.setAttribute("address", rs.getString("address"));
            request.setAttribute("city", rs.getString("city"));
            request.setAttribute("state", rs.getString("state"));
            request.setAttribute("country", rs.getString("country"));
            request.setAttribute("pin", rs.getString("pin"));
            request.setAttribute("dob", rs.getString("dob")); // important for input[type=date]
        }

        request.getRequestDispatcher("editprofile.jsp").forward(request, response);

    } catch (Exception e) {
        e.printStackTrace();
    }
        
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
        
       HttpSession session = request.getSession(false);

    // Session check
    if (session == null || session.getAttribute("login_id") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String loginId = session.getAttribute("login_id").toString();

    try {
        Connection con = Dbconn.getConnection();

        String sql = "UPDATE user_master SET "
                   + "username=?, email=?, phone=?, address=?, city=?, state=?, "
                   + "country=?, pin=?, dob=? WHERE login_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, request.getParameter("username"));
        ps.setString(2, request.getParameter("email"));
        ps.setString(3, request.getParameter("phone"));
        ps.setString(4, request.getParameter("address"));
        ps.setString(5, request.getParameter("city"));
        ps.setString(6, request.getParameter("state"));
        ps.setString(7, request.getParameter("country"));
        ps.setString(8, request.getParameter("pin"));
        ps.setString(9, request.getParameter("dob"));
        ps.setString(10, loginId);

        ps.executeUpdate();

        // redirect to profile page after update
        response.sendRedirect("Profile");

    } catch (Exception e) {
        e.printStackTrace();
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
