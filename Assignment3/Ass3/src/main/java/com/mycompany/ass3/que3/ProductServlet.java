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

/**
 *
 * @author root
 */
@WebServlet(name = "ProductServlet", urlPatterns = {"/ProductServlet"})
public class ProductServlet extends HttpServlet {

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
            out.println("<title>Servlet ProductServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductServlet at " + request.getContextPath() + "</h1>");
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
    @EJB
ProductBean bean;

@EJB
CategoryBean cbean;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
       String action = request.getParameter("action");

    try {

        if(action != null && action.equals("add")){

            // LOAD CATEGORY FOR DROPDOWN
            List<Category> list = cbean.getAllCategories();
            request.setAttribute("categoryList", list);

            request.getRequestDispatcher("que3_jsp/addProduct.jsp")
                    .forward(request, response);
        }

        else{

            // SHOW PRODUCT LIST
            List<Product> productList = bean.getAllProducts();
            request.setAttribute("productList", productList);

            request.getRequestDispatcher("que3_jsp/viewProduct.jsp")
                    .forward(request, response);
        }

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
        
        
         String action = request.getParameter("action");

try{

// ADD PRODUCT
if(action.equals("add")){

String name=request.getParameter("product_name");
double price=Double.parseDouble(request.getParameter("price"));
int stock=Integer.parseInt(request.getParameter("stock"));
int cid=Integer.parseInt(request.getParameter("category_id"));

bean.addProduct(name,price,stock,cid);

}

// DELETE PRODUCT
if(action.equals("delete")){

int id=Integer.parseInt(request.getParameter("id"));

bean.deleteProduct(id);

}

// UPDATE PRODUCT
if(action.equals("update")){

int id=Integer.parseInt(request.getParameter("id"));

String name=request.getParameter("product_name");
double price=Double.parseDouble(request.getParameter("price"));
int stock=Integer.parseInt(request.getParameter("stock"));
int cid=Integer.parseInt(request.getParameter("category_id"));

bean.updateProduct(id,name,price,stock,cid);

}

response.sendRedirect(request.getContextPath()+"/ProductServlet");

}catch(Exception e){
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
