<%-- 
    Document   : profile
    Created on : 21-Jan-2026, 9:35:56 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
      
        <br/>
        
        <h2>Welcome ${sessionScope.user}</h2>
       
        
        <h2>My Profile</h2>
        <p><b>Username:</b> <%= request.getAttribute("username") %></p>
<p><b>Login ID:</b> <%= request.getAttribute("login_id") %></p>
<p><b>Email:</b> <%= request.getAttribute("email") %></p>
<p><b>Phone:</b> <%= request.getAttribute("phone") %></p>
<p><b>Address:</b> <%= request.getAttribute("address") %></p>
<p><b>City:</b> <%= request.getAttribute("city") %></p>
<p><b>State:</b> <%= request.getAttribute("state") %></p>
<p><b>Country:</b> <%= request.getAttribute("country") %></p>
<p><b>Pin:</b> <%= request.getAttribute("pin") %></p>
<p><b>Date of Birth:</b> <%= request.getAttribute("dob") %></p>

<br>
<a href="EditProfile">Edit Profile</a> |
<a href="ProductList">View Products</a> |
<a href="Logout">Logout</a>


    </body>
</html>
