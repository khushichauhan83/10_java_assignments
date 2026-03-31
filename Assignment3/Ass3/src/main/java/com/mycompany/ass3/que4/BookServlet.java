package com.mycompany.ass3.que4;

import jakarta.ejb.EJB;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.util.HashMap;
import java.util.List;

@WebServlet(name="BookServlet",urlPatterns={"/BookServlet"})
public class BookServlet extends HttpServlet {

@EJB
BookBean bean;

@Override
protected void doGet(HttpServletRequest request,HttpServletResponse response)
throws ServletException,IOException{

try{

List<Book> list = bean.getAllBooks();

request.setAttribute("bookList",list);

request.getRequestDispatcher("que4_jsp/books.jsp")
.forward(request,response);

}catch(Exception e){
e.printStackTrace();
}

}

@Override
protected void doPost(HttpServletRequest request,HttpServletResponse response)
throws ServletException,IOException{
    
    try{

int id=Integer.parseInt(request.getParameter("book_id"));

Book b = bean.getBook(id);

HttpSession session=request.getSession();

HashMap<Integer,Book> cart =
(HashMap<Integer,Book>)session.getAttribute("cart");

if(cart==null){
cart=new HashMap<>();
}

cart.put(id,b);

session.setAttribute("cart",cart);

response.sendRedirect(request.getContextPath()+"/BookServlet");

}catch(Exception e){
e.printStackTrace();
}

}

}